package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class AuthenticatorService extends Service {
    public static p50 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (!intent.getAction().equals("android.accounts.AccountAuthenticator")) {
            return null;
        }
        p50 p50Var = a;
        if (p50Var == null) {
            p50Var = new p50(this);
            a = p50Var;
        }
        return p50Var.getIBinder();
    }
}
