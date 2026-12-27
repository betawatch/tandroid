package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class ContactsSyncAdapterService extends Service {
    public static e03 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        e03 e03Var = a;
        if (e03Var == null) {
            e03Var = new e03(this, true);
            a = e03Var;
        }
        return e03Var.getSyncAdapterBinder();
    }
}
