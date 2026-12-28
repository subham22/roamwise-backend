package com.roamwise.dto.guide;

import java.util.List;

/** Practical travel info shown under a guide's itinerary; stored as JSON on Guide.travelInfo. */
public record GuideTravelInfo(String overview, String bestTimeToVisit, String howToReach, String gettingAround,
                              String budget, List<String> tips, List<Faq> faqs,
                              String whereToStay, List<String> foodToTry, List<PlaceInfo> places) {

    public record Faq(String question, String answer) {}

    /** A short "what to see here" description for one itinerary place, matched to the activity by exact name. */
    public record PlaceInfo(String name, String about) {}
}
