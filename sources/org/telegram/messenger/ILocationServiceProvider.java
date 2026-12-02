package org.telegram.messenger;

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public interface ILocationServiceProvider {
    public static final int PRIORITY_BALANCED_POWER_ACCURACY = 1;
    public static final int PRIORITY_HIGH_ACCURACY = 0;
    public static final int PRIORITY_LOW_POWER = 2;
    public static final int PRIORITY_NO_POWER = 3;
    public static final int STATUS_RESOLUTION_REQUIRED = 1;
    public static final int STATUS_SETTINGS_CHANGE_UNAVAILABLE = 2;
    public static final int STATUS_SUCCESS = 0;

    void checkLocationSettings(qm5 qm5Var, su2 su2Var);

    boolean checkServices();

    void getLastLocation(su2 su2Var);

    void init(Context context);

    qm5 onCreateLocationRequest();

    rm5 onCreateLocationServicesAPI(Context context, nm5 nm5Var, om5 om5Var);

    void removeLocationUpdates(pm5 pm5Var);

    void requestLocationUpdates(qm5 qm5Var, pm5 pm5Var);
}
