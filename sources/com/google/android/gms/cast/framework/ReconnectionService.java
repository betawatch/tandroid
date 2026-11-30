package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class ReconnectionService extends Service {
    public static final mf6 b = new mf6("ReconnectionService", null);
    public dhd a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        dhd dhdVar = this.a;
        if (dhdVar != null) {
            try {
                sgd sgdVar = (sgd) dhdVar;
                Parcel R = sgdVar.R();
                xnd.c(R, intent);
                Parcel T = sgdVar.T(R, 3);
                IBinder readStrongBinder = T.readStrongBinder();
                T.recycle();
                return readStrongBinder;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onBind", dhd.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        zl5 zl5Var;
        zl5 zl5Var2;
        kd1 c = kd1.c(this);
        oca b2 = c.b();
        b2.getClass();
        dhd dhdVar = null;
        try {
            did didVar = b2.a;
            Parcel T = didVar.T(didVar.R(), 7);
            zl5Var = ws7.T(T.readStrongBinder());
            T.recycle();
        } catch (RemoteException e) {
            oca.c.a(e, "Unable to call %s on %s.", "getWrappedThis", did.class.getSimpleName());
            zl5Var = null;
        }
        vye.e("Must be called from the main thread.");
        mdd mddVar = c.d;
        mddVar.getClass();
        try {
            ggd ggdVar = mddVar.a;
            Parcel T2 = ggdVar.T(ggdVar.R(), 5);
            zl5Var2 = ws7.T(T2.readStrongBinder());
            T2.recycle();
        } catch (RemoteException e2) {
            mdd.b.a(e2, "Unable to call %s on %s.", "getWrappedThis", ggd.class.getSimpleName());
            zl5Var2 = null;
        }
        mf6 mf6Var = jed.a;
        if (zl5Var != null && zl5Var2 != null) {
            try {
                dhdVar = jed.b(getApplicationContext()).a0(new ws7(this), zl5Var, zl5Var2);
            } catch (RemoteException | hi7 e3) {
                jed.a.a(e3, "Unable to call %s on %s.", "newReconnectionServiceImpl", efd.class.getSimpleName());
            }
        }
        this.a = dhdVar;
        if (dhdVar != null) {
            try {
                sgd sgdVar = (sgd) dhdVar;
                sgdVar.V(sgdVar.R(), 1);
            } catch (RemoteException e4) {
                b.a(e4, "Unable to call %s on %s.", "onCreate", dhd.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        dhd dhdVar = this.a;
        if (dhdVar != null) {
            try {
                sgd sgdVar = (sgd) dhdVar;
                sgdVar.V(sgdVar.R(), 4);
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onDestroy", dhd.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        dhd dhdVar = this.a;
        if (dhdVar != null) {
            try {
                sgd sgdVar = (sgd) dhdVar;
                Parcel R = sgdVar.R();
                xnd.c(R, intent);
                R.writeInt(i);
                R.writeInt(i2);
                Parcel T = sgdVar.T(R, 2);
                int readInt = T.readInt();
                T.recycle();
                return readInt;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onStartCommand", dhd.class.getSimpleName());
            }
        }
        return 2;
    }
}
