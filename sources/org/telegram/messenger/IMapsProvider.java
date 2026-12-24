package org.telegram.messenger;

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    tq5 loadRawResourceStyle(Context context, int i);

    pq5 newCameraUpdateLatLng(xq5 xq5Var);

    pq5 newCameraUpdateLatLngBounds(rq5 rq5Var, int i);

    pq5 newCameraUpdateLatLngZoom(xq5 xq5Var, float f);

    qq5 onCreateCircleOptions();

    sq5 onCreateLatLngBoundsBuilder();

    uq5 onCreateMapView(Context context);

    vq5 onCreateMarkerOptions();
}
