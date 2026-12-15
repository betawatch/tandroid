package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class ReconnectionService extends Service {
    public static final bl6 b = new bl6("ReconnectionService", null);
    public hpd a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        hpd hpdVar = this.a;
        if (hpdVar != null) {
            try {
                wod wodVar = (wod) hpdVar;
                Parcel R = wodVar.R();
                awd.c(R, intent);
                Parcel T = wodVar.T(R, 3);
                IBinder readStrongBinder = T.readStrongBinder();
                T.recycle();
                return readStrongBinder;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onBind", hpd.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        jr5 jr5Var;
        jr5 jr5Var2;
        we1 c = we1.c(this);
        gja b2 = c.b();
        b2.getClass();
        hpd hpdVar = null;
        try {
            hqd hqdVar = b2.a;
            Parcel T = hqdVar.T(hqdVar.R(), 7);
            jr5Var = hz7.T(T.readStrongBinder());
            T.recycle();
        } catch (RemoteException e) {
            gja.c.a(e, "Unable to call %s on %s.", "getWrappedThis", hqd.class.getSimpleName());
            jr5Var = null;
        }
        j7f.e("Must be called from the main thread.");
        pld pldVar = c.d;
        pldVar.getClass();
        try {
            jod jodVar = pldVar.a;
            Parcel T2 = jodVar.T(jodVar.R(), 5);
            jr5Var2 = hz7.T(T2.readStrongBinder());
            T2.recycle();
        } catch (RemoteException e2) {
            pld.b.a(e2, "Unable to call %s on %s.", "getWrappedThis", jod.class.getSimpleName());
            jr5Var2 = null;
        }
        bl6 bl6Var = mmd.a;
        if (jr5Var != null && jr5Var2 != null) {
            try {
                hpdVar = mmd.b(getApplicationContext()).a0(new hz7(this), jr5Var, jr5Var2);
            } catch (RemoteException | on7 e3) {
                mmd.a.a(e3, "Unable to call %s on %s.", "newReconnectionServiceImpl", hnd.class.getSimpleName());
            }
        }
        this.a = hpdVar;
        if (hpdVar != null) {
            try {
                wod wodVar = (wod) hpdVar;
                wodVar.V(wodVar.R(), 1);
            } catch (RemoteException e4) {
                b.a(e4, "Unable to call %s on %s.", "onCreate", hpd.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        hpd hpdVar = this.a;
        if (hpdVar != null) {
            try {
                wod wodVar = (wod) hpdVar;
                wodVar.V(wodVar.R(), 4);
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onDestroy", hpd.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        hpd hpdVar = this.a;
        if (hpdVar != null) {
            try {
                wod wodVar = (wod) hpdVar;
                Parcel R = wodVar.R();
                awd.c(R, intent);
                R.writeInt(i);
                R.writeInt(i2);
                Parcel T = wodVar.T(R, 2);
                int readInt = T.readInt();
                T.recycle();
                return readInt;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onStartCommand", hpd.class.getSimpleName());
            }
        }
        return 2;
    }
}
