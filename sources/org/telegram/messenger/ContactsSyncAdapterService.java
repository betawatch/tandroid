package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class ContactsSyncAdapterService extends Service {
    public static n03 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        n03 n03Var = a;
        if (n03Var == null) {
            n03Var = new n03(this, true);
            a = n03Var;
        }
        return n03Var.getSyncAdapterBinder();
    }
}
