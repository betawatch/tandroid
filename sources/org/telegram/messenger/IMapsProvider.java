package org.telegram.messenger;

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    fq5 loadRawResourceStyle(Context context, int i);

    bq5 newCameraUpdateLatLng(jq5 jq5Var);

    bq5 newCameraUpdateLatLngBounds(dq5 dq5Var, int i);

    bq5 newCameraUpdateLatLngZoom(jq5 jq5Var, float f);

    cq5 onCreateCircleOptions();

    eq5 onCreateLatLngBoundsBuilder();

    gq5 onCreateMapView(Context context);

    hq5 onCreateMarkerOptions();
}
