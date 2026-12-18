package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class ContactsSyncAdapterService extends Service {
    public static kz2 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        kz2 kz2Var = a;
        if (kz2Var == null) {
            kz2Var = new kz2(this, true);
            a = kz2Var;
        }
        return kz2Var.getSyncAdapterBinder();
    }
}
