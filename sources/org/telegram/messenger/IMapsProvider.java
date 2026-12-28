package org.telegram.messenger;

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    jq5 loadRawResourceStyle(Context context, int i);

    fq5 newCameraUpdateLatLng(nq5 nq5Var);

    fq5 newCameraUpdateLatLngBounds(hq5 hq5Var, int i);

    fq5 newCameraUpdateLatLngZoom(nq5 nq5Var, float f);

    gq5 onCreateCircleOptions();

    iq5 onCreateLatLngBoundsBuilder();

    kq5 onCreateMapView(Context context);

    lq5 onCreateMarkerOptions();
}
