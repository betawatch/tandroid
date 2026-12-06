package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class ContactsSyncAdapterService extends Service {
    public static rx2 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        rx2 rx2Var = a;
        if (rx2Var == null) {
            rx2Var = new rx2(this, true);
            a = rx2Var;
        }
        return rx2Var.getSyncAdapterBinder();
    }
}
