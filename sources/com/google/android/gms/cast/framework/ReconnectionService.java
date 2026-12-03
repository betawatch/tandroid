package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class ReconnectionService extends Service {
    public static final ji6 b = new ji6("ReconnectionService", null);
    public zkd a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        zkd zkdVar = this.a;
        if (zkdVar != null) {
            try {
                okd okdVar = (okd) zkdVar;
                Parcel R = okdVar.R();
                trd.c(R, intent);
                Parcel T = okdVar.T(R, 3);
                IBinder readStrongBinder = T.readStrongBinder();
                T.recycle();
                return readStrongBinder;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onBind", zkd.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        vo5 vo5Var;
        vo5 vo5Var2;
        ie1 c = ie1.c(this);
        ofa b2 = c.b();
        b2.getClass();
        zkd zkdVar = null;
        try {
            zld zldVar = b2.a;
            Parcel T = zldVar.T(zldVar.R(), 7);
            vo5Var = zv7.T(T.readStrongBinder());
            T.recycle();
        } catch (RemoteException e) {
            ofa.c.a(e, "Unable to call %s on %s.", "getWrappedThis", zld.class.getSimpleName());
            vo5Var = null;
        }
        v2f.e("Must be called from the main thread.");
        hhd hhdVar = c.d;
        hhdVar.getClass();
        try {
            bkd bkdVar = hhdVar.a;
            Parcel T2 = bkdVar.T(bkdVar.R(), 5);
            vo5Var2 = zv7.T(T2.readStrongBinder());
            T2.recycle();
        } catch (RemoteException e2) {
            hhd.b.a(e2, "Unable to call %s on %s.", "getWrappedThis", bkd.class.getSimpleName());
            vo5Var2 = null;
        }
        ji6 ji6Var = eid.a;
        if (vo5Var != null && vo5Var2 != null) {
            try {
                zkdVar = eid.b(getApplicationContext()).a0(new zv7(this), vo5Var, vo5Var2);
            } catch (RemoteException | el7 e3) {
                eid.a.a(e3, "Unable to call %s on %s.", "newReconnectionServiceImpl", zid.class.getSimpleName());
            }
        }
        this.a = zkdVar;
        if (zkdVar != null) {
            try {
                okd okdVar = (okd) zkdVar;
                okdVar.V(okdVar.R(), 1);
            } catch (RemoteException e4) {
                b.a(e4, "Unable to call %s on %s.", "onCreate", zkd.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        zkd zkdVar = this.a;
        if (zkdVar != null) {
            try {
                okd okdVar = (okd) zkdVar;
                okdVar.V(okdVar.R(), 4);
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onDestroy", zkd.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        zkd zkdVar = this.a;
        if (zkdVar != null) {
            try {
                okd okdVar = (okd) zkdVar;
                Parcel R = okdVar.R();
                trd.c(R, intent);
                R.writeInt(i);
                R.writeInt(i2);
                Parcel T = okdVar.T(R, 2);
                int readInt = T.readInt();
                T.recycle();
                return readInt;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onStartCommand", zkd.class.getSimpleName());
            }
        }
        return 2;
    }
}
