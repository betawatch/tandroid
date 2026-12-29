package org.telegram.messenger;

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    lq5 loadRawResourceStyle(Context context, int i);

    hq5 newCameraUpdateLatLng(pq5 pq5Var);

    hq5 newCameraUpdateLatLngBounds(jq5 jq5Var, int i);

    hq5 newCameraUpdateLatLngZoom(pq5 pq5Var, float f);

    iq5 onCreateCircleOptions();

    kq5 onCreateLatLngBoundsBuilder();

    mq5 onCreateMapView(Context context);

    nq5 onCreateMarkerOptions();
}
