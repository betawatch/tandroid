package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public class ContactsSyncAdapterService extends Service {
    public static tw2 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        tw2 tw2Var = a;
        if (tw2Var == null) {
            tw2Var = new tw2(this, true);
            a = tw2Var;
        }
        return tw2Var.getSyncAdapterBinder();
    }
}
