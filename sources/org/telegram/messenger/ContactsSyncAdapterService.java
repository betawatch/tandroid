package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
