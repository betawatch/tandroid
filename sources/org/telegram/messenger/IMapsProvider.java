package org.telegram.messenger;

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    zl5 loadRawResourceStyle(Context context, int i);

    vl5 newCameraUpdateLatLng(dm5 dm5Var);

    vl5 newCameraUpdateLatLngBounds(xl5 xl5Var, int i);

    vl5 newCameraUpdateLatLngZoom(dm5 dm5Var, float f);

    wl5 onCreateCircleOptions();

    yl5 onCreateLatLngBoundsBuilder();

    am5 onCreateMapView(Context context);

    bm5 onCreateMarkerOptions();
}
