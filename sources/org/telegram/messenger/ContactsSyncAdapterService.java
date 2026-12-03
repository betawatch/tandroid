package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public class ContactsSyncAdapterService extends Service {
    public static nx2 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        nx2 nx2Var = a;
        if (nx2Var == null) {
            nx2Var = new nx2(this, true);
            a = nx2Var;
        }
        return nx2Var.getSyncAdapterBinder();
    }
}
