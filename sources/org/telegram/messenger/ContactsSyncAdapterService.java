package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
