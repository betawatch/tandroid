package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
