package org.telegram.messenger;

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    hl5 loadRawResourceStyle(Context context, int i);

    dl5 newCameraUpdateLatLng(ll5 ll5Var);

    dl5 newCameraUpdateLatLngBounds(fl5 fl5Var, int i);

    dl5 newCameraUpdateLatLngZoom(ll5 ll5Var, float f);

    el5 onCreateCircleOptions();

    gl5 onCreateLatLngBoundsBuilder();

    il5 onCreateMapView(Context context);

    jl5 onCreateMarkerOptions();
}
