package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
