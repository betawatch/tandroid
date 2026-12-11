package org.telegram.messenger;

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    ip5 loadRawResourceStyle(Context context, int i);

    ep5 newCameraUpdateLatLng(mp5 mp5Var);

    ep5 newCameraUpdateLatLngBounds(gp5 gp5Var, int i);

    ep5 newCameraUpdateLatLngZoom(mp5 mp5Var, float f);

    fp5 onCreateCircleOptions();

    hp5 onCreateLatLngBoundsBuilder();

    jp5 onCreateMapView(Context context);

    kp5 onCreateMarkerOptions();
}
