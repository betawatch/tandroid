package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class ReconnectionService extends Service {
    public static final jq6 b = new jq6("ReconnectionService", null);
    public tzd a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        tzd tzdVar = this.a;
        if (tzdVar != null) {
            try {
                izd izdVar = (izd) tzdVar;
                Parcel R = izdVar.R();
                l6e.c(R, intent);
                Parcel T = izdVar.T(R, 3);
                IBinder readStrongBinder = T.readStrongBinder();
                T.recycle();
                return readStrongBinder;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onBind", tzd.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        ew5 ew5Var;
        ew5 ew5Var2;
        nf1 c = nf1.c(this);
        gra b2 = c.b();
        b2.getClass();
        tzd tzdVar = null;
        try {
            t0e t0eVar = b2.a;
            Parcel T = t0eVar.T(t0eVar.R(), 7);
            ew5Var = l58.T(T.readStrongBinder());
            T.recycle();
        } catch (RemoteException e) {
            gra.c.a(e, "Unable to call %s on %s.", "getWrappedThis", t0e.class.getSimpleName());
            ew5Var = null;
        }
        mif.e("Must be called from the main thread.");
        gwd gwdVar = c.d;
        gwdVar.getClass();
        try {
            xyd xydVar = gwdVar.a;
            Parcel T2 = xydVar.T(xydVar.R(), 5);
            ew5Var2 = l58.T(T2.readStrongBinder());
            T2.recycle();
        } catch (RemoteException e2) {
            gwd.b.a(e2, "Unable to call %s on %s.", "getWrappedThis", xyd.class.getSimpleName());
            ew5Var2 = null;
        }
        jq6 jq6Var = axd.a;
        if (ew5Var != null && ew5Var2 != null) {
            try {
                tzdVar = axd.b(getApplicationContext()).a0(new l58(this), ew5Var, ew5Var2);
            } catch (RemoteException | it7 e3) {
                axd.a.a(e3, "Unable to call %s on %s.", "newReconnectionServiceImpl", vxd.class.getSimpleName());
            }
        }
        this.a = tzdVar;
        if (tzdVar != null) {
            try {
                izd izdVar = (izd) tzdVar;
                izdVar.V(izdVar.R(), 1);
            } catch (RemoteException e4) {
                b.a(e4, "Unable to call %s on %s.", "onCreate", tzd.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        tzd tzdVar = this.a;
        if (tzdVar != null) {
            try {
                izd izdVar = (izd) tzdVar;
                izdVar.V(izdVar.R(), 4);
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onDestroy", tzd.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        tzd tzdVar = this.a;
        if (tzdVar != null) {
            try {
                izd izdVar = (izd) tzdVar;
                Parcel R = izdVar.R();
                l6e.c(R, intent);
                R.writeInt(i);
                R.writeInt(i2);
                Parcel T = izdVar.T(R, 2);
                int readInt = T.readInt();
                T.recycle();
                return readInt;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onStartCommand", tzd.class.getSimpleName());
            }
        }
        return 2;
    }
}
