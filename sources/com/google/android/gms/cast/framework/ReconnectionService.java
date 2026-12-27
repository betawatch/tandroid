package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class ReconnectionService extends Service {
    public static final jr6 b = new jr6("ReconnectionService", null);
    public zjf a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        zjf zjfVar = this.a;
        if (zjfVar != null) {
            try {
                ojf ojfVar = (ojf) zjfVar;
                Parcel R = ojfVar.R();
                sqf.c(R, intent);
                Parcel T = ojfVar.T(R, 3);
                IBinder readStrongBinder = T.readStrongBinder();
                T.recycle();
                return readStrongBinder;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onBind", zjf.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        ax5 ax5Var;
        ax5 ax5Var2;
        gg1 c = gg1.c(this);
        qra b2 = c.b();
        b2.getClass();
        zjf zjfVar = null;
        try {
            zkf zkfVar = b2.a;
            Parcel T = zkfVar.T(zkfVar.R(), 7);
            ax5Var = h68.T(T.readStrongBinder());
            T.recycle();
        } catch (RemoteException e) {
            qra.c.a(e, "Unable to call %s on %s.", "getWrappedThis", zkf.class.getSimpleName());
            ax5Var = null;
        }
        t2h.e("Must be called from the main thread.");
        mgf mgfVar = c.d;
        mgfVar.getClass();
        try {
            djf djfVar = mgfVar.a;
            Parcel T2 = djfVar.T(djfVar.R(), 5);
            ax5Var2 = h68.T(T2.readStrongBinder());
            T2.recycle();
        } catch (RemoteException e2) {
            mgf.b.a(e2, "Unable to call %s on %s.", "getWrappedThis", djf.class.getSimpleName());
            ax5Var2 = null;
        }
        jr6 jr6Var = ghf.a;
        if (ax5Var != null && ax5Var2 != null) {
            try {
                zjfVar = ghf.b(getApplicationContext()).a0(new h68(this), ax5Var, ax5Var2);
            } catch (RemoteException | cu7 e3) {
                ghf.a.a(e3, "Unable to call %s on %s.", "newReconnectionServiceImpl", bif.class.getSimpleName());
            }
        }
        this.a = zjfVar;
        if (zjfVar != null) {
            try {
                ojf ojfVar = (ojf) zjfVar;
                ojfVar.V(ojfVar.R(), 1);
            } catch (RemoteException e4) {
                b.a(e4, "Unable to call %s on %s.", "onCreate", zjf.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        zjf zjfVar = this.a;
        if (zjfVar != null) {
            try {
                ojf ojfVar = (ojf) zjfVar;
                ojfVar.V(ojfVar.R(), 4);
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onDestroy", zjf.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        zjf zjfVar = this.a;
        if (zjfVar != null) {
            try {
                ojf ojfVar = (ojf) zjfVar;
                Parcel R = ojfVar.R();
                sqf.c(R, intent);
                R.writeInt(i);
                R.writeInt(i2);
                Parcel T = ojfVar.T(R, 2);
                int readInt = T.readInt();
                T.recycle();
                return readInt;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onStartCommand", zjf.class.getSimpleName());
            }
        }
        return 2;
    }
}
