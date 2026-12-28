package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class ContactsSyncAdapterService extends Service {
    public static lx2 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        lx2 lx2Var = a;
        if (lx2Var == null) {
            lx2Var = new lx2(this, true);
            a = lx2Var;
        }
        return lx2Var.getSyncAdapterBinder();
    }
}
