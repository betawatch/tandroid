package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class ReconnectionService extends Service {
    public static final dg6 b = new dg6("ReconnectionService", null);
    public ang a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        ang angVar = this.a;
        if (angVar != null) {
            try {
                pmg pmgVar = (pmg) angVar;
                Parcel R = pmgVar.R();
                rtg.c(R, intent);
                Parcel T = pmgVar.T(R, 3);
                IBinder readStrongBinder = T.readStrongBinder();
                T.recycle();
                return readStrongBinder;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onBind", ang.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        lm5 lm5Var;
        lm5 lm5Var2;
        ee1 c = ee1.c(this);
        g9a b2 = c.b();
        b2.getClass();
        ang angVar = null;
        try {
            aog aogVar = b2.a;
            Parcel T = aogVar.T(aogVar.R(), 7);
            lm5Var = xt7.T(T.readStrongBinder());
            T.recycle();
        } catch (RemoteException e) {
            g9a.c.a(e, "Unable to call %s on %s.", "getWrappedThis", aog.class.getSimpleName());
            lm5Var = null;
        }
        c7i.e("Must be called from the main thread.");
        ljg ljgVar = c.d;
        ljgVar.getClass();
        try {
            emg emgVar = ljgVar.a;
            Parcel T2 = emgVar.T(emgVar.R(), 5);
            lm5Var2 = xt7.T(T2.readStrongBinder());
            T2.recycle();
        } catch (RemoteException e2) {
            ljg.b.a(e2, "Unable to call %s on %s.", "getWrappedThis", emg.class.getSimpleName());
            lm5Var2 = null;
        }
        dg6 dg6Var = fkg.a;
        if (lm5Var != null && lm5Var2 != null) {
            try {
                angVar = fkg.b(getApplicationContext()).a0(new xt7(this), lm5Var, lm5Var2);
            } catch (RemoteException | xh7 e3) {
                fkg.a.a(e3, "Unable to call %s on %s.", "newReconnectionServiceImpl", alg.class.getSimpleName());
            }
        }
        this.a = angVar;
        if (angVar != null) {
            try {
                pmg pmgVar = (pmg) angVar;
                pmgVar.V(pmgVar.R(), 1);
            } catch (RemoteException e4) {
                b.a(e4, "Unable to call %s on %s.", "onCreate", ang.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        ang angVar = this.a;
        if (angVar != null) {
            try {
                pmg pmgVar = (pmg) angVar;
                pmgVar.V(pmgVar.R(), 4);
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onDestroy", ang.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ang angVar = this.a;
        if (angVar != null) {
            try {
                pmg pmgVar = (pmg) angVar;
                Parcel R = pmgVar.R();
                rtg.c(R, intent);
                R.writeInt(i);
                R.writeInt(i2);
                Parcel T = pmgVar.T(R, 2);
                int readInt = T.readInt();
                T.recycle();
                return readInt;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onStartCommand", ang.class.getSimpleName());
            }
        }
        return 2;
    }
}
