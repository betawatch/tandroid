package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
