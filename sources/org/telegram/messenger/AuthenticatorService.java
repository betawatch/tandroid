package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
