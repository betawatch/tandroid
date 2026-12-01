package org.telegram.messenger;

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    xm5 loadRawResourceStyle(Context context, int i);

    tm5 newCameraUpdateLatLng(bn5 bn5Var);

    tm5 newCameraUpdateLatLngBounds(vm5 vm5Var, int i);

    tm5 newCameraUpdateLatLngZoom(bn5 bn5Var, float f);

    um5 onCreateCircleOptions();

    wm5 onCreateLatLngBoundsBuilder();

    ym5 onCreateMapView(Context context);

    zm5 onCreateMarkerOptions();
}
