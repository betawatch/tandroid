package org.telegram.messenger;

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    zn5 loadRawResourceStyle(Context context, int i);

    vn5 newCameraUpdateLatLng(do5 do5Var);

    vn5 newCameraUpdateLatLngBounds(xn5 xn5Var, int i);

    vn5 newCameraUpdateLatLngZoom(do5 do5Var, float f);

    wn5 onCreateCircleOptions();

    yn5 onCreateLatLngBoundsBuilder();

    ao5 onCreateMapView(Context context);

    bo5 onCreateMarkerOptions();
}
