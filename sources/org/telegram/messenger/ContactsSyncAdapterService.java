package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class ContactsSyncAdapterService extends Service {
    public static cy2 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        cy2 cy2Var = a;
        if (cy2Var == null) {
            cy2Var = new cy2(this, true);
            a = cy2Var;
        }
        return cy2Var.getSyncAdapterBinder();
    }
}
