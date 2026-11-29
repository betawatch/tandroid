package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class ContactsSyncAdapterService extends Service {
    public static vw2 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        vw2 vw2Var = a;
        if (vw2Var == null) {
            vw2Var = new vw2(this, true);
            a = vw2Var;
        }
        return vw2Var.getSyncAdapterBinder();
    }
}
