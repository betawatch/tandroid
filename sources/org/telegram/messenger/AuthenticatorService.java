package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class AuthenticatorService extends Service {
    public static o60 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (!intent.getAction().equals("android.accounts.AccountAuthenticator")) {
            return null;
        }
        o60 o60Var = a;
        if (o60Var == null) {
            o60Var = new o60(this);
            a = o60Var;
        }
        return o60Var.getIBinder();
    }
}
