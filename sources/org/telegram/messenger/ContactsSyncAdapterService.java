package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
