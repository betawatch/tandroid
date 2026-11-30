package org.telegram.messenger;

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    vk5 loadRawResourceStyle(Context context, int i);

    rk5 newCameraUpdateLatLng(zk5 zk5Var);

    rk5 newCameraUpdateLatLngBounds(tk5 tk5Var, int i);

    rk5 newCameraUpdateLatLngZoom(zk5 zk5Var, float f);

    sk5 onCreateCircleOptions();

    uk5 onCreateLatLngBoundsBuilder();

    wk5 onCreateMapView(Context context);

    xk5 onCreateMarkerOptions();
}
