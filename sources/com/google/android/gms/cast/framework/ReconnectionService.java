package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class ReconnectionService extends Service {
    public static final oh6 b = new oh6("ReconnectionService", null);
    public zjd a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        zjd zjdVar = this.a;
        if (zjdVar != null) {
            try {
                ojd ojdVar = (ojd) zjdVar;
                Parcel R = ojdVar.R();
                tqd.c(R, intent);
                Parcel T = ojdVar.T(R, 3);
                IBinder readStrongBinder = T.readStrongBinder();
                T.recycle();
                return readStrongBinder;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onBind", zjd.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        ao5 ao5Var;
        ao5 ao5Var2;
        wd1 c = wd1.c(this);
        zea b2 = c.b();
        b2.getClass();
        zjd zjdVar = null;
        try {
            zkd zkdVar = b2.a;
            Parcel T = zkdVar.T(zkdVar.R(), 7);
            ao5Var = jv7.T(T.readStrongBinder());
            T.recycle();
        } catch (RemoteException e) {
            zea.c.a(e, "Unable to call %s on %s.", "getWrappedThis", zkd.class.getSimpleName());
            ao5Var = null;
        }
        x1f.e("Must be called from the main thread.");
        igd igdVar = c.d;
        igdVar.getClass();
        try {
            cjd cjdVar = igdVar.a;
            Parcel T2 = cjdVar.T(cjdVar.R(), 5);
            ao5Var2 = jv7.T(T2.readStrongBinder());
            T2.recycle();
        } catch (RemoteException e2) {
            igd.b.a(e2, "Unable to call %s on %s.", "getWrappedThis", cjd.class.getSimpleName());
            ao5Var2 = null;
        }
        oh6 oh6Var = fhd.a;
        if (ao5Var != null && ao5Var2 != null) {
            try {
                zjdVar = fhd.b(getApplicationContext()).a0(new jv7(this), ao5Var, ao5Var2);
            } catch (RemoteException | lk7 e3) {
                fhd.a.a(e3, "Unable to call %s on %s.", "newReconnectionServiceImpl", aid.class.getSimpleName());
            }
        }
        this.a = zjdVar;
        if (zjdVar != null) {
            try {
                ojd ojdVar = (ojd) zjdVar;
                ojdVar.V(ojdVar.R(), 1);
            } catch (RemoteException e4) {
                b.a(e4, "Unable to call %s on %s.", "onCreate", zjd.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        zjd zjdVar = this.a;
        if (zjdVar != null) {
            try {
                ojd ojdVar = (ojd) zjdVar;
                ojdVar.V(ojdVar.R(), 4);
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onDestroy", zjd.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        zjd zjdVar = this.a;
        if (zjdVar != null) {
            try {
                ojd ojdVar = (ojd) zjdVar;
                Parcel R = ojdVar.R();
                tqd.c(R, intent);
                R.writeInt(i);
                R.writeInt(i2);
                Parcel T = ojdVar.T(R, 2);
                int readInt = T.readInt();
                T.recycle();
                return readInt;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onStartCommand", zjd.class.getSimpleName());
            }
        }
        return 2;
    }
}
