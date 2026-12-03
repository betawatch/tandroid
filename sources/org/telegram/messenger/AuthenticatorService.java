package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class AuthenticatorService extends Service {
    public static c60 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (!intent.getAction().equals("android.accounts.AccountAuthenticator")) {
            return null;
        }
        c60 c60Var = a;
        if (c60Var == null) {
            c60Var = new c60(this);
            a = c60Var;
        }
        return c60Var.getIBinder();
    }
}
