package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
