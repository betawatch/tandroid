package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
