package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class AuthenticatorService extends Service {
    public static f60 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (!intent.getAction().equals("android.accounts.AccountAuthenticator")) {
            return null;
        }
        f60 f60Var = a;
        if (f60Var == null) {
            f60Var = new f60(this);
            a = f60Var;
        }
        return f60Var.getIBinder();
    }
}
