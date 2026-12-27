package org.telegram.messenger;

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public interface ILocationServiceProvider {
    public static final int PRIORITY_BALANCED_POWER_ACCURACY = 1;
    public static final int PRIORITY_HIGH_ACCURACY = 0;
    public static final int PRIORITY_LOW_POWER = 2;
    public static final int PRIORITY_NO_POWER = 3;
    public static final int STATUS_RESOLUTION_REQUIRED = 1;
    public static final int STATUS_SETTINGS_CHANGE_UNAVAILABLE = 2;
    public static final int STATUS_SUCCESS = 0;

    void checkLocationSettings(qv5 qv5Var, fy2 fy2Var);

    boolean checkServices();

    void getLastLocation(fy2 fy2Var);

    void init(Context context);

    qv5 onCreateLocationRequest();

    rv5 onCreateLocationServicesAPI(Context context, nv5 nv5Var, ov5 ov5Var);

    void removeLocationUpdates(pv5 pv5Var);

    void requestLocationUpdates(qv5 qv5Var, pv5 pv5Var);
}
