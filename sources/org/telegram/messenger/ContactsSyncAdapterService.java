package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class ContactsSyncAdapterService extends Service {
    public static yv2 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        yv2 yv2Var = a;
        if (yv2Var == null) {
            yv2Var = new yv2(this, true);
            a = yv2Var;
        }
        return yv2Var.getSyncAdapterBinder();
    }
}
