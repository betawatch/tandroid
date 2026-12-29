package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class AuthenticatorService extends Service {
    public static h70 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (!intent.getAction().equals("android.accounts.AccountAuthenticator")) {
            return null;
        }
        h70 h70Var = a;
        if (h70Var == null) {
            h70Var = new h70(this);
            a = h70Var;
        }
        return h70Var.getIBinder();
    }
}
