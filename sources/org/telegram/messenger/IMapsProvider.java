package org.telegram.messenger;

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    iq5 loadRawResourceStyle(Context context, int i);

    eq5 newCameraUpdateLatLng(mq5 mq5Var);

    eq5 newCameraUpdateLatLngBounds(gq5 gq5Var, int i);

    eq5 newCameraUpdateLatLngZoom(mq5 mq5Var, float f);

    fq5 onCreateCircleOptions();

    hq5 onCreateLatLngBoundsBuilder();

    jq5 onCreateMapView(Context context);

    kq5 onCreateMarkerOptions();
}
