package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
