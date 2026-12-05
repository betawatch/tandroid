package org.telegram.messenger;

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public interface ILocationServiceProvider {
    public static final int PRIORITY_BALANCED_POWER_ACCURACY = 1;
    public static final int PRIORITY_HIGH_ACCURACY = 0;
    public static final int PRIORITY_LOW_POWER = 2;
    public static final int PRIORITY_NO_POWER = 3;
    public static final int STATUS_RESOLUTION_REQUIRED = 1;
    public static final int STATUS_SETTINGS_CHANGE_UNAVAILABLE = 2;
    public static final int STATUS_SUCCESS = 0;

    void checkLocationSettings(tn5 tn5Var, lv2 lv2Var);

    boolean checkServices();

    void getLastLocation(lv2 lv2Var);

    void init(Context context);

    tn5 onCreateLocationRequest();

    un5 onCreateLocationServicesAPI(Context context, qn5 qn5Var, rn5 rn5Var);

    void removeLocationUpdates(sn5 sn5Var);

    void requestLocationUpdates(tn5 tn5Var, sn5 sn5Var);
}
