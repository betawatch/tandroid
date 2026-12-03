package org.telegram.messenger;

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public interface ILocationServiceProvider {
    public static final int PRIORITY_BALANCED_POWER_ACCURACY = 1;
    public static final int PRIORITY_HIGH_ACCURACY = 0;
    public static final int PRIORITY_LOW_POWER = 2;
    public static final int PRIORITY_NO_POWER = 3;
    public static final int STATUS_RESOLUTION_REQUIRED = 1;
    public static final int STATUS_SETTINGS_CHANGE_UNAVAILABLE = 2;
    public static final int STATUS_SUCCESS = 0;

    void checkLocationSettings(ln5 ln5Var, lv2 lv2Var);

    boolean checkServices();

    void getLastLocation(lv2 lv2Var);

    void init(Context context);

    ln5 onCreateLocationRequest();

    mn5 onCreateLocationServicesAPI(Context context, in5 in5Var, jn5 jn5Var);

    void removeLocationUpdates(kn5 kn5Var);

    void requestLocationUpdates(ln5 ln5Var, kn5 kn5Var);
}
