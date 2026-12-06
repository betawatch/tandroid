package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class AuthenticatorService extends Service {
    public static i60 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (!intent.getAction().equals("android.accounts.AccountAuthenticator")) {
            return null;
        }
        i60 i60Var = a;
        if (i60Var == null) {
            i60Var = new i60(this);
            a = i60Var;
        }
        return i60Var.getIBinder();
    }
}
