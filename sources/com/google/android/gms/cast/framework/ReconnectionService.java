package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class ReconnectionService extends Service {
    public static final dk6 b = new dk6("ReconnectionService", null);
    public fnd a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        fnd fndVar = this.a;
        if (fndVar != null) {
            try {
                umd umdVar = (umd) fndVar;
                Parcel R = umdVar.R();
                ztd.c(R, intent);
                Parcel T = umdVar.T(R, 3);
                IBinder readStrongBinder = T.readStrongBinder();
                T.recycle();
                return readStrongBinder;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onBind", fnd.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        mq5 mq5Var;
        mq5 mq5Var2;
        se1 c = se1.c(this);
        tha b2 = c.b();
        b2.getClass();
        fnd fndVar = null;
        try {
            fod fodVar = b2.a;
            Parcel T = fodVar.T(fodVar.R(), 7);
            mq5Var = hy7.T(T.readStrongBinder());
            T.recycle();
        } catch (RemoteException e) {
            tha.c.a(e, "Unable to call %s on %s.", "getWrappedThis", fod.class.getSimpleName());
            mq5Var = null;
        }
        f5f.e("Must be called from the main thread.");
        mjd mjdVar = c.d;
        mjdVar.getClass();
        try {
            hmd hmdVar = mjdVar.a;
            Parcel T2 = hmdVar.T(hmdVar.R(), 5);
            mq5Var2 = hy7.T(T2.readStrongBinder());
            T2.recycle();
        } catch (RemoteException e2) {
            mjd.b.a(e2, "Unable to call %s on %s.", "getWrappedThis", hmd.class.getSimpleName());
            mq5Var2 = null;
        }
        dk6 dk6Var = jkd.a;
        if (mq5Var != null && mq5Var2 != null) {
            try {
                fndVar = jkd.b(getApplicationContext()).a0(new hy7(this), mq5Var, mq5Var2);
            } catch (RemoteException | om7 e3) {
                jkd.a.a(e3, "Unable to call %s on %s.", "newReconnectionServiceImpl", fld.class.getSimpleName());
            }
        }
        this.a = fndVar;
        if (fndVar != null) {
            try {
                umd umdVar = (umd) fndVar;
                umdVar.V(umdVar.R(), 1);
            } catch (RemoteException e4) {
                b.a(e4, "Unable to call %s on %s.", "onCreate", fnd.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        fnd fndVar = this.a;
        if (fndVar != null) {
            try {
                umd umdVar = (umd) fndVar;
                umdVar.V(umdVar.R(), 4);
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onDestroy", fnd.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        fnd fndVar = this.a;
        if (fndVar != null) {
            try {
                umd umdVar = (umd) fndVar;
                Parcel R = umdVar.R();
                ztd.c(R, intent);
                R.writeInt(i);
                R.writeInt(i2);
                Parcel T = umdVar.T(R, 2);
                int readInt = T.readInt();
                T.recycle();
                return readInt;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onStartCommand", fnd.class.getSimpleName());
            }
        }
        return 2;
    }
}
