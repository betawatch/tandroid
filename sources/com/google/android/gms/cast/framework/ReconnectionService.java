package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class ReconnectionService extends Service {
    public static final pr6 b = new pr6("ReconnectionService", null);
    public y0e a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        y0e y0eVar = this.a;
        if (y0eVar != null) {
            try {
                n0e n0eVar = (n0e) y0eVar;
                Parcel R = n0eVar.R();
                r7e.c(R, intent);
                Parcel T = n0eVar.T(R, 3);
                IBinder readStrongBinder = T.readStrongBinder();
                T.recycle();
                return readStrongBinder;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onBind", y0e.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        hx5 hx5Var;
        hx5 hx5Var2;
        lg1 c = lg1.c(this);
        xra b2 = c.b();
        b2.getClass();
        y0e y0eVar = null;
        try {
            y1e y1eVar = b2.a;
            Parcel T = y1eVar.T(y1eVar.R(), 7);
            hx5Var = m68.T(T.readStrongBinder());
            T.recycle();
        } catch (RemoteException e) {
            xra.c.a(e, "Unable to call %s on %s.", "getWrappedThis", y1e.class.getSimpleName());
            hx5Var = null;
        }
        rjf.e("Must be called from the main thread.");
        lxd lxdVar = c.d;
        lxdVar.getClass();
        try {
            c0e c0eVar = lxdVar.a;
            Parcel T2 = c0eVar.T(c0eVar.R(), 5);
            hx5Var2 = m68.T(T2.readStrongBinder());
            T2.recycle();
        } catch (RemoteException e2) {
            lxd.b.a(e2, "Unable to call %s on %s.", "getWrappedThis", c0e.class.getSimpleName());
            hx5Var2 = null;
        }
        pr6 pr6Var = fyd.a;
        if (hx5Var != null && hx5Var2 != null) {
            try {
                y0eVar = fyd.b(getApplicationContext()).a0(new m68(this), hx5Var, hx5Var2);
            } catch (RemoteException | gu7 e3) {
                fyd.a.a(e3, "Unable to call %s on %s.", "newReconnectionServiceImpl", azd.class.getSimpleName());
            }
        }
        this.a = y0eVar;
        if (y0eVar != null) {
            try {
                n0e n0eVar = (n0e) y0eVar;
                n0eVar.V(n0eVar.R(), 1);
            } catch (RemoteException e4) {
                b.a(e4, "Unable to call %s on %s.", "onCreate", y0e.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        y0e y0eVar = this.a;
        if (y0eVar != null) {
            try {
                n0e n0eVar = (n0e) y0eVar;
                n0eVar.V(n0eVar.R(), 4);
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onDestroy", y0e.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        y0e y0eVar = this.a;
        if (y0eVar != null) {
            try {
                n0e n0eVar = (n0e) y0eVar;
                Parcel R = n0eVar.R();
                r7e.c(R, intent);
                R.writeInt(i);
                R.writeInt(i2);
                Parcel T = n0eVar.T(R, 2);
                int readInt = T.readInt();
                T.recycle();
                return readInt;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onStartCommand", y0e.class.getSimpleName());
            }
        }
        return 2;
    }
}
