package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class ReconnectionService extends Service {
    public static final ql6 b = new ql6("ReconnectionService", null);
    public tsd a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        tsd tsdVar = this.a;
        if (tsdVar != null) {
            try {
                isd isdVar = (isd) tsdVar;
                Parcel R = isdVar.R();
                ozd.c(R, intent);
                Parcel T = isdVar.T(R, 3);
                IBinder readStrongBinder = T.readStrongBinder();
                T.recycle();
                return readStrongBinder;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onBind", tsd.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        xr5 xr5Var;
        xr5 xr5Var2;
        se1 c = se1.c(this);
        fla b2 = c.b();
        b2.getClass();
        tsd tsdVar = null;
        try {
            ttd ttdVar = b2.a;
            Parcel T = ttdVar.T(ttdVar.R(), 7);
            xr5Var = o08.T(T.readStrongBinder());
            T.recycle();
        } catch (RemoteException e) {
            fla.c.a(e, "Unable to call %s on %s.", "getWrappedThis", ttd.class.getSimpleName());
            xr5Var = null;
        }
        saf.e("Must be called from the main thread.");
        bpd bpdVar = c.d;
        bpdVar.getClass();
        try {
            vrd vrdVar = bpdVar.a;
            Parcel T2 = vrdVar.T(vrdVar.R(), 5);
            xr5Var2 = o08.T(T2.readStrongBinder());
            T2.recycle();
        } catch (RemoteException e2) {
            bpd.b.a(e2, "Unable to call %s on %s.", "getWrappedThis", vrd.class.getSimpleName());
            xr5Var2 = null;
        }
        ql6 ql6Var = ypd.a;
        if (xr5Var != null && xr5Var2 != null) {
            try {
                tsdVar = ypd.b(getApplicationContext()).a0(new o08(this), xr5Var, xr5Var2);
            } catch (RemoteException | to7 e3) {
                ypd.a.a(e3, "Unable to call %s on %s.", "newReconnectionServiceImpl", tqd.class.getSimpleName());
            }
        }
        this.a = tsdVar;
        if (tsdVar != null) {
            try {
                isd isdVar = (isd) tsdVar;
                isdVar.V(isdVar.R(), 1);
            } catch (RemoteException e4) {
                b.a(e4, "Unable to call %s on %s.", "onCreate", tsd.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        tsd tsdVar = this.a;
        if (tsdVar != null) {
            try {
                isd isdVar = (isd) tsdVar;
                isdVar.V(isdVar.R(), 4);
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onDestroy", tsd.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        tsd tsdVar = this.a;
        if (tsdVar != null) {
            try {
                isd isdVar = (isd) tsdVar;
                Parcel R = isdVar.R();
                ozd.c(R, intent);
                R.writeInt(i);
                R.writeInt(i2);
                Parcel T = isdVar.T(R, 2);
                int readInt = T.readInt();
                T.recycle();
                return readInt;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onStartCommand", tsd.class.getSimpleName());
            }
        }
        return 2;
    }
}
