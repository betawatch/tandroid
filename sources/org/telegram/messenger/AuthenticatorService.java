package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class AuthenticatorService extends Service {
    public static c70 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (!intent.getAction().equals("android.accounts.AccountAuthenticator")) {
            return null;
        }
        c70 c70Var = a;
        if (c70Var == null) {
            c70Var = new c70(this);
            a = c70Var;
        }
        return c70Var.getIBinder();
    }
}
