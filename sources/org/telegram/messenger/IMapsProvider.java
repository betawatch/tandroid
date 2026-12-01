package org.telegram.messenger;

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    wm5 loadRawResourceStyle(Context context, int i);

    sm5 newCameraUpdateLatLng(an5 an5Var);

    sm5 newCameraUpdateLatLngBounds(um5 um5Var, int i);

    sm5 newCameraUpdateLatLngZoom(an5 an5Var, float f);

    tm5 onCreateCircleOptions();

    vm5 onCreateLatLngBoundsBuilder();

    xm5 onCreateMapView(Context context);

    ym5 onCreateMarkerOptions();
}
