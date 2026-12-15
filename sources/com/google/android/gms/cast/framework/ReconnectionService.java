package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class ReconnectionService extends Service {
    public static final el6 b = new el6("ReconnectionService", null);
    public lpd a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        lpd lpdVar = this.a;
        if (lpdVar != null) {
            try {
                apd apdVar = (apd) lpdVar;
                Parcel R = apdVar.R();
                ewd.c(R, intent);
                Parcel T = apdVar.T(R, 3);
                IBinder readStrongBinder = T.readStrongBinder();
                T.recycle();
                return readStrongBinder;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onBind", lpd.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        mr5 mr5Var;
        mr5 mr5Var2;
        we1 c = we1.c(this);
        jja b2 = c.b();
        b2.getClass();
        lpd lpdVar = null;
        try {
            lqd lqdVar = b2.a;
            Parcel T = lqdVar.T(lqdVar.R(), 7);
            mr5Var = kz7.T(T.readStrongBinder());
            T.recycle();
        } catch (RemoteException e) {
            jja.c.a(e, "Unable to call %s on %s.", "getWrappedThis", lqd.class.getSimpleName());
            mr5Var = null;
        }
        n7f.e("Must be called from the main thread.");
        tld tldVar = c.d;
        tldVar.getClass();
        try {
            nod nodVar = tldVar.a;
            Parcel T2 = nodVar.T(nodVar.R(), 5);
            mr5Var2 = kz7.T(T2.readStrongBinder());
            T2.recycle();
        } catch (RemoteException e2) {
            tld.b.a(e2, "Unable to call %s on %s.", "getWrappedThis", nod.class.getSimpleName());
            mr5Var2 = null;
        }
        el6 el6Var = qmd.a;
        if (mr5Var != null && mr5Var2 != null) {
            try {
                lpdVar = qmd.b(getApplicationContext()).a0(new kz7(this), mr5Var, mr5Var2);
            } catch (RemoteException | rn7 e3) {
                qmd.a.a(e3, "Unable to call %s on %s.", "newReconnectionServiceImpl", lnd.class.getSimpleName());
            }
        }
        this.a = lpdVar;
        if (lpdVar != null) {
            try {
                apd apdVar = (apd) lpdVar;
                apdVar.V(apdVar.R(), 1);
            } catch (RemoteException e4) {
                b.a(e4, "Unable to call %s on %s.", "onCreate", lpd.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        lpd lpdVar = this.a;
        if (lpdVar != null) {
            try {
                apd apdVar = (apd) lpdVar;
                apdVar.V(apdVar.R(), 4);
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onDestroy", lpd.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        lpd lpdVar = this.a;
        if (lpdVar != null) {
            try {
                apd apdVar = (apd) lpdVar;
                Parcel R = apdVar.R();
                ewd.c(R, intent);
                R.writeInt(i);
                R.writeInt(i2);
                Parcel T = apdVar.T(R, 2);
                int readInt = T.readInt();
                T.recycle();
                return readInt;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onStartCommand", lpd.class.getSimpleName());
            }
        }
        return 2;
    }
}
