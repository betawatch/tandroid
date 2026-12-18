package org.telegram.messenger;

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    av5 loadRawResourceStyle(Context context, int i);

    wu5 newCameraUpdateLatLng(ev5 ev5Var);

    wu5 newCameraUpdateLatLngBounds(yu5 yu5Var, int i);

    wu5 newCameraUpdateLatLngZoom(ev5 ev5Var, float f);

    xu5 onCreateCircleOptions();

    zu5 onCreateLatLngBoundsBuilder();

    bv5 onCreateMapView(Context context);

    cv5 onCreateMarkerOptions();
}
