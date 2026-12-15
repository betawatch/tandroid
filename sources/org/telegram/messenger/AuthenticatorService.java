package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class AuthenticatorService extends Service {
    public static o60 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (!intent.getAction().equals("android.accounts.AccountAuthenticator")) {
            return null;
        }
        o60 o60Var = a;
        if (o60Var == null) {
            o60Var = new o60(this);
            a = o60Var;
        }
        return o60Var.getIBinder();
    }
}
