package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class ReconnectionService extends Service {
    public static final zk6 b = new zk6("ReconnectionService", null);
    public xod a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        xod xodVar = this.a;
        if (xodVar != null) {
            try {
                mod modVar = (mod) xodVar;
                Parcel R = modVar.R();
                qvd.c(R, intent);
                Parcel T = modVar.T(R, 3);
                IBinder readStrongBinder = T.readStrongBinder();
                T.recycle();
                return readStrongBinder;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onBind", xod.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        hr5 hr5Var;
        hr5 hr5Var2;
        we1 c = we1.c(this);
        dja b2 = c.b();
        b2.getClass();
        xod xodVar = null;
        try {
            xpd xpdVar = b2.a;
            Parcel T = xpdVar.T(xpdVar.R(), 7);
            hr5Var = ez7.T(T.readStrongBinder());
            T.recycle();
        } catch (RemoteException e) {
            dja.c.a(e, "Unable to call %s on %s.", "getWrappedThis", xpd.class.getSimpleName());
            hr5Var = null;
        }
        z6f.e("Must be called from the main thread.");
        gld gldVar = c.d;
        gldVar.getClass();
        try {
            aod aodVar = gldVar.a;
            Parcel T2 = aodVar.T(aodVar.R(), 5);
            hr5Var2 = ez7.T(T2.readStrongBinder());
            T2.recycle();
        } catch (RemoteException e2) {
            gld.b.a(e2, "Unable to call %s on %s.", "getWrappedThis", aod.class.getSimpleName());
            hr5Var2 = null;
        }
        zk6 zk6Var = dmd.a;
        if (hr5Var != null && hr5Var2 != null) {
            try {
                xodVar = dmd.b(getApplicationContext()).a0(new ez7(this), hr5Var, hr5Var2);
            } catch (RemoteException | ln7 e3) {
                dmd.a.a(e3, "Unable to call %s on %s.", "newReconnectionServiceImpl", ymd.class.getSimpleName());
            }
        }
        this.a = xodVar;
        if (xodVar != null) {
            try {
                mod modVar = (mod) xodVar;
                modVar.V(modVar.R(), 1);
            } catch (RemoteException e4) {
                b.a(e4, "Unable to call %s on %s.", "onCreate", xod.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        xod xodVar = this.a;
        if (xodVar != null) {
            try {
                mod modVar = (mod) xodVar;
                modVar.V(modVar.R(), 4);
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onDestroy", xod.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        xod xodVar = this.a;
        if (xodVar != null) {
            try {
                mod modVar = (mod) xodVar;
                Parcel R = modVar.R();
                qvd.c(R, intent);
                R.writeInt(i);
                R.writeInt(i2);
                Parcel T = modVar.T(R, 2);
                int readInt = T.readInt();
                T.recycle();
                return readInt;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onStartCommand", xod.class.getSimpleName());
            }
        }
        return 2;
    }
}
