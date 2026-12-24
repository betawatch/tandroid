package org.telegram.messenger;

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    hw5 loadRawResourceStyle(Context context, int i);

    dw5 newCameraUpdateLatLng(lw5 lw5Var);

    dw5 newCameraUpdateLatLngBounds(fw5 fw5Var, int i);

    dw5 newCameraUpdateLatLngZoom(lw5 lw5Var, float f);

    ew5 onCreateCircleOptions();

    gw5 onCreateLatLngBoundsBuilder();

    iw5 onCreateMapView(Context context);

    jw5 onCreateMarkerOptions();
}
