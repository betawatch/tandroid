package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class AuthenticatorService extends Service {
    public static f50 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (!intent.getAction().equals("android.accounts.AccountAuthenticator")) {
            return null;
        }
        f50 f50Var = a;
        if (f50Var == null) {
            f50Var = new f50(this);
            a = f50Var;
        }
        return f50Var.getIBinder();
    }
}
