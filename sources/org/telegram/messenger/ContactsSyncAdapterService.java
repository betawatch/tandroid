package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class ContactsSyncAdapterService extends Service {
    public static mx2 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        mx2 mx2Var = a;
        if (mx2Var == null) {
            mx2Var = new mx2(this, true);
            a = mx2Var;
        }
        return mx2Var.getSyncAdapterBinder();
    }
}
