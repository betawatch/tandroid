package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class ReconnectionService extends Service {
    public static final rg6 b = new rg6("ReconnectionService", null);
    public vid a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        vid vidVar = this.a;
        if (vidVar != null) {
            try {
                kid kidVar = (kid) vidVar;
                Parcel R = kidVar.R();
                ppd.c(R, intent);
                Parcel T = kidVar.T(R, 3);
                IBinder readStrongBinder = T.readStrongBinder();
                T.recycle();
                return readStrongBinder;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onBind", vid.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        dn5 dn5Var;
        dn5 dn5Var2;
        kd1 c = kd1.c(this);
        uda b2 = c.b();
        b2.getClass();
        vid vidVar = null;
        try {
            vjd vjdVar = b2.a;
            Parcel T = vjdVar.T(vjdVar.R(), 7);
            dn5Var = eu7.T(T.readStrongBinder());
            T.recycle();
        } catch (RemoteException e) {
            uda.c.a(e, "Unable to call %s on %s.", "getWrappedThis", vjd.class.getSimpleName());
            dn5Var = null;
        }
        r0f.e("Must be called from the main thread.");
        efd efdVar = c.d;
        efdVar.getClass();
        try {
            yhd yhdVar = efdVar.a;
            Parcel T2 = yhdVar.T(yhdVar.R(), 5);
            dn5Var2 = eu7.T(T2.readStrongBinder());
            T2.recycle();
        } catch (RemoteException e2) {
            efd.b.a(e2, "Unable to call %s on %s.", "getWrappedThis", yhd.class.getSimpleName());
            dn5Var2 = null;
        }
        rg6 rg6Var = bgd.a;
        if (dn5Var != null && dn5Var2 != null) {
            try {
                vidVar = bgd.b(getApplicationContext()).a0(new eu7(this), dn5Var, dn5Var2);
            } catch (RemoteException | kj7 e3) {
                bgd.a.a(e3, "Unable to call %s on %s.", "newReconnectionServiceImpl", wgd.class.getSimpleName());
            }
        }
        this.a = vidVar;
        if (vidVar != null) {
            try {
                kid kidVar = (kid) vidVar;
                kidVar.V(kidVar.R(), 1);
            } catch (RemoteException e4) {
                b.a(e4, "Unable to call %s on %s.", "onCreate", vid.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        vid vidVar = this.a;
        if (vidVar != null) {
            try {
                kid kidVar = (kid) vidVar;
                kidVar.V(kidVar.R(), 4);
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onDestroy", vid.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        vid vidVar = this.a;
        if (vidVar != null) {
            try {
                kid kidVar = (kid) vidVar;
                Parcel R = kidVar.R();
                ppd.c(R, intent);
                R.writeInt(i);
                R.writeInt(i2);
                Parcel T = kidVar.T(R, 2);
                int readInt = T.readInt();
                T.recycle();
                return readInt;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onStartCommand", vid.class.getSimpleName());
            }
        }
        return 2;
    }
}
