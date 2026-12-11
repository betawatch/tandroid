package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class ContactsSyncAdapterService extends Service {
    public static tx2 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        tx2 tx2Var = a;
        if (tx2Var == null) {
            tx2Var = new tx2(this, true);
            a = tx2Var;
        }
        return tx2Var.getSyncAdapterBinder();
    }
}
