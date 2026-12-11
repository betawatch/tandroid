package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class AuthenticatorService extends Service {
    public static n60 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (!intent.getAction().equals("android.accounts.AccountAuthenticator")) {
            return null;
        }
        n60 n60Var = a;
        if (n60Var == null) {
            n60Var = new n60(this);
            a = n60Var;
        }
        return n60Var.getIBinder();
    }
}
