package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class ReconnectionService extends Service {
    public static final sr6 b = new sr6("ReconnectionService", null);
    public h2e a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        h2e h2eVar = this.a;
        if (h2eVar != null) {
            try {
                w1e w1eVar = (w1e) h2eVar;
                Parcel R = w1eVar.R();
                a9e.c(R, intent);
                Parcel T = w1eVar.T(R, 3);
                IBinder readStrongBinder = T.readStrongBinder();
                T.recycle();
                return readStrongBinder;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onBind", h2e.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        lx5 lx5Var;
        lx5 lx5Var2;
        ng1 c = ng1.c(this);
        xsa b2 = c.b();
        b2.getClass();
        h2e h2eVar = null;
        try {
            h3e h3eVar = b2.a;
            Parcel T = h3eVar.T(h3eVar.R(), 7);
            lx5Var = a78.T(T.readStrongBinder());
            T.recycle();
        } catch (RemoteException e) {
            xsa.c.a(e, "Unable to call %s on %s.", "getWrappedThis", h3e.class.getSimpleName());
            lx5Var = null;
        }
        zkf.e("Must be called from the main thread.");
        uyd uydVar = c.d;
        uydVar.getClass();
        try {
            l1e l1eVar = uydVar.a;
            Parcel T2 = l1eVar.T(l1eVar.R(), 5);
            lx5Var2 = a78.T(T2.readStrongBinder());
            T2.recycle();
        } catch (RemoteException e2) {
            uyd.b.a(e2, "Unable to call %s on %s.", "getWrappedThis", l1e.class.getSimpleName());
            lx5Var2 = null;
        }
        sr6 sr6Var = ozd.a;
        if (lx5Var != null && lx5Var2 != null) {
            try {
                h2eVar = ozd.b(getApplicationContext()).a0(new a78(this), lx5Var, lx5Var2);
            } catch (RemoteException | uu7 e3) {
                ozd.a.a(e3, "Unable to call %s on %s.", "newReconnectionServiceImpl", j0e.class.getSimpleName());
            }
        }
        this.a = h2eVar;
        if (h2eVar != null) {
            try {
                w1e w1eVar = (w1e) h2eVar;
                w1eVar.V(w1eVar.R(), 1);
            } catch (RemoteException e4) {
                b.a(e4, "Unable to call %s on %s.", "onCreate", h2e.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        h2e h2eVar = this.a;
        if (h2eVar != null) {
            try {
                w1e w1eVar = (w1e) h2eVar;
                w1eVar.V(w1eVar.R(), 4);
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onDestroy", h2e.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        h2e h2eVar = this.a;
        if (h2eVar != null) {
            try {
                w1e w1eVar = (w1e) h2eVar;
                Parcel R = w1eVar.R();
                a9e.c(R, intent);
                R.writeInt(i);
                R.writeInt(i2);
                Parcel T = w1eVar.T(R, 2);
                int readInt = T.readInt();
                T.recycle();
                return readInt;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onStartCommand", h2e.class.getSimpleName());
            }
        }
        return 2;
    }
}
