package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class ReconnectionService extends Service {
    public static final zi6 b = new zi6("ReconnectionService", null);
    public tmd a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        tmd tmdVar = this.a;
        if (tmdVar != null) {
            try {
                imd imdVar = (imd) tmdVar;
                Parcel R = imdVar.R();
                ntd.c(R, intent);
                Parcel T = imdVar.T(R, 3);
                IBinder readStrongBinder = T.readStrongBinder();
                T.recycle();
                return readStrongBinder;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onBind", tmd.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        jp5 jp5Var;
        jp5 jp5Var2;
        oe1 c = oe1.c(this);
        gha b2 = c.b();
        b2.getClass();
        tmd tmdVar = null;
        try {
            tnd tndVar = b2.a;
            Parcel T = tndVar.T(tndVar.R(), 7);
            jp5Var = px7.T(T.readStrongBinder());
            T.recycle();
        } catch (RemoteException e) {
            gha.c.a(e, "Unable to call %s on %s.", "getWrappedThis", tnd.class.getSimpleName());
            jp5Var = null;
        }
        r4f.e("Must be called from the main thread.");
        bjd bjdVar = c.d;
        bjdVar.getClass();
        try {
            vld vldVar = bjdVar.a;
            Parcel T2 = vldVar.T(vldVar.R(), 5);
            jp5Var2 = px7.T(T2.readStrongBinder());
            T2.recycle();
        } catch (RemoteException e2) {
            bjd.b.a(e2, "Unable to call %s on %s.", "getWrappedThis", vld.class.getSimpleName());
            jp5Var2 = null;
        }
        zi6 zi6Var = yjd.a;
        if (jp5Var != null && jp5Var2 != null) {
            try {
                tmdVar = yjd.b(getApplicationContext()).a0(new px7(this), jp5Var, jp5Var2);
            } catch (RemoteException | vl7 e3) {
                yjd.a.a(e3, "Unable to call %s on %s.", "newReconnectionServiceImpl", tkd.class.getSimpleName());
            }
        }
        this.a = tmdVar;
        if (tmdVar != null) {
            try {
                imd imdVar = (imd) tmdVar;
                imdVar.V(imdVar.R(), 1);
            } catch (RemoteException e4) {
                b.a(e4, "Unable to call %s on %s.", "onCreate", tmd.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        tmd tmdVar = this.a;
        if (tmdVar != null) {
            try {
                imd imdVar = (imd) tmdVar;
                imdVar.V(imdVar.R(), 4);
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onDestroy", tmd.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        tmd tmdVar = this.a;
        if (tmdVar != null) {
            try {
                imd imdVar = (imd) tmdVar;
                Parcel R = imdVar.R();
                ntd.c(R, intent);
                R.writeInt(i);
                R.writeInt(i2);
                Parcel T = imdVar.T(R, 2);
                int readInt = T.readInt();
                T.recycle();
                return readInt;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onStartCommand", tmd.class.getSimpleName());
            }
        }
        return 2;
    }
}
