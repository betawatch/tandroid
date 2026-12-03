package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class ContactsSyncAdapterService extends Service {
    public static nx2 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        nx2 nx2Var = a;
        if (nx2Var == null) {
            nx2Var = new nx2(this, true);
            a = nx2Var;
        }
        return nx2Var.getSyncAdapterBinder();
    }
}
