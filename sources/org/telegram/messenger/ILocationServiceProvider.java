package org.telegram.messenger;

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
