package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class AuthenticatorService extends Service {
    public static z70 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (!intent.getAction().equals("android.accounts.AccountAuthenticator")) {
            return null;
        }
        z70 z70Var = a;
        if (z70Var == null) {
            z70Var = new z70(this);
            a = z70Var;
        }
        return z70Var.getIBinder();
    }
}
