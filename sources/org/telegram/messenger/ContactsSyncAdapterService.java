package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class ContactsSyncAdapterService extends Service {
    public static fy2 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        fy2 fy2Var = a;
        if (fy2Var == null) {
            fy2Var = new fy2(this, true);
            a = fy2Var;
        }
        return fy2Var.getSyncAdapterBinder();
    }
}
