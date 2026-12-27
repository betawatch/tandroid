package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class ContactsSyncAdapterService extends Service {
    public static f03 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        f03 f03Var = a;
        if (f03Var == null) {
            f03Var = new f03(this, true);
            a = f03Var;
        }
        return f03Var.getSyncAdapterBinder();
    }
}
