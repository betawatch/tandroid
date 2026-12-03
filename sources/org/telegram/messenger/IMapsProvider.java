package org.telegram.messenger;

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    sn5 loadRawResourceStyle(Context context, int i);

    on5 newCameraUpdateLatLng(wn5 wn5Var);

    on5 newCameraUpdateLatLngBounds(qn5 qn5Var, int i);

    on5 newCameraUpdateLatLngZoom(wn5 wn5Var, float f);

    pn5 onCreateCircleOptions();

    rn5 onCreateLatLngBoundsBuilder();

    tn5 onCreateMapView(Context context);

    un5 onCreateMarkerOptions();
}
