package org.telegram.messenger;

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    wv5 loadRawResourceStyle(Context context, int i);

    sv5 newCameraUpdateLatLng(aw5 aw5Var);

    sv5 newCameraUpdateLatLngBounds(uv5 uv5Var, int i);

    sv5 newCameraUpdateLatLngZoom(aw5 aw5Var, float f);

    tv5 onCreateCircleOptions();

    vv5 onCreateLatLngBoundsBuilder();

    xv5 onCreateMapView(Context context);

    yv5 onCreateMarkerOptions();
}
