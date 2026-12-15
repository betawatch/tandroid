package org.telegram.messenger;

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public interface ILocationServiceProvider {
    public static final int PRIORITY_BALANCED_POWER_ACCURACY = 1;
    public static final int PRIORITY_HIGH_ACCURACY = 0;
    public static final int PRIORITY_LOW_POWER = 2;
    public static final int PRIORITY_NO_POWER = 3;
    public static final int STATUS_RESOLUTION_REQUIRED = 1;
    public static final int STATUS_SETTINGS_CHANGE_UNAVAILABLE = 2;
    public static final int STATUS_SUCCESS = 0;

    void checkLocationSettings(zp5 zp5Var, fw2 fw2Var);

    boolean checkServices();

    void getLastLocation(fw2 fw2Var);

    void init(Context context);

    zp5 onCreateLocationRequest();

    aq5 onCreateLocationServicesAPI(Context context, wp5 wp5Var, xp5 xp5Var);

    void removeLocationUpdates(yp5 yp5Var);

    void requestLocationUpdates(zp5 zp5Var, yp5 yp5Var);
}
