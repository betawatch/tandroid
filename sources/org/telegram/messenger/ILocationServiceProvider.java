package org.telegram.messenger;

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public interface ILocationServiceProvider {
    public static final int PRIORITY_BALANCED_POWER_ACCURACY = 1;
    public static final int PRIORITY_HIGH_ACCURACY = 0;
    public static final int PRIORITY_LOW_POWER = 2;
    public static final int PRIORITY_NO_POWER = 3;
    public static final int STATUS_RESOLUTION_REQUIRED = 1;
    public static final int STATUS_SETTINGS_CHANGE_UNAVAILABLE = 2;
    public static final int STATUS_SUCCESS = 0;

    void checkLocationSettings(bl5 bl5Var, dt2 dt2Var);

    boolean checkServices();

    void getLastLocation(dt2 dt2Var);

    void init(Context context);

    bl5 onCreateLocationRequest();

    cl5 onCreateLocationServicesAPI(Context context, yk5 yk5Var, zk5 zk5Var);

    void removeLocationUpdates(al5 al5Var);

    void requestLocationUpdates(bl5 bl5Var, al5 al5Var);
}
