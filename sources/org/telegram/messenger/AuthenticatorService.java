package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class AuthenticatorService extends Service {
    public static x70 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (!intent.getAction().equals("android.accounts.AccountAuthenticator")) {
            return null;
        }
        x70 x70Var = a;
        if (x70Var == null) {
            x70Var = new x70(this);
            a = x70Var;
        }
        return x70Var.getIBinder();
    }
}
