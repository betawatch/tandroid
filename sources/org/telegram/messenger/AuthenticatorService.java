package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
