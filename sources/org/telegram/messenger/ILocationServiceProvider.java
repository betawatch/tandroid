package org.telegram.messenger;

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public interface ILocationServiceProvider {
    public static final int PRIORITY_BALANCED_POWER_ACCURACY = 1;
    public static final int PRIORITY_HIGH_ACCURACY = 0;
    public static final int PRIORITY_LOW_POWER = 2;
    public static final int PRIORITY_NO_POWER = 3;
    public static final int STATUS_RESOLUTION_REQUIRED = 1;
    public static final int STATUS_SETTINGS_CHANGE_UNAVAILABLE = 2;
    public static final int STATUS_SUCCESS = 0;

    void checkLocationSettings(uu5 uu5Var, lx2 lx2Var);

    boolean checkServices();

    void getLastLocation(lx2 lx2Var);

    void init(Context context);

    uu5 onCreateLocationRequest();

    vu5 onCreateLocationServicesAPI(Context context, ru5 ru5Var, su5 su5Var);

    void removeLocationUpdates(tu5 tu5Var);

    void requestLocationUpdates(uu5 uu5Var, tu5 tu5Var);
}
