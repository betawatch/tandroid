package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class ContactsSyncAdapterService extends Service {
    public static l03 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        l03 l03Var = a;
        if (l03Var == null) {
            l03Var = new l03(this, true);
            a = l03Var;
        }
        return l03Var.getSyncAdapterBinder();
    }
}
