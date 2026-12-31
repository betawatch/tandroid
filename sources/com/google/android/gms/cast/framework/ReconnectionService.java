package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class ReconnectionService extends Service {
    public static final ii6 b = new ii6("ReconnectionService", null);
    public fng a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        fng fngVar = this.a;
        if (fngVar != null) {
            try {
                umg umgVar = (umg) fngVar;
                Parcel R = umgVar.R();
                ytg.c(R, intent);
                Parcel T = umgVar.T(R, 3);
                IBinder readStrongBinder = T.readStrongBinder();
                T.recycle();
                return readStrongBinder;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onBind", fng.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        jo5 jo5Var;
        jo5 jo5Var2;
        ke1 c = ke1.c(this);
        tda b2 = c.b();
        b2.getClass();
        fng fngVar = null;
        try {
            fog fogVar = b2.a;
            Parcel T = fogVar.T(fogVar.R(), 7);
            jo5Var = nw7.T(T.readStrongBinder());
            T.recycle();
        } catch (RemoteException e) {
            tda.c.a(e, "Unable to call %s on %s.", "getWrappedThis", fog.class.getSimpleName());
            jo5Var = null;
        }
        z6i.e("Must be called from the main thread.");
        rjg rjgVar = c.d;
        rjgVar.getClass();
        try {
            jmg jmgVar = rjgVar.a;
            Parcel T2 = jmgVar.T(jmgVar.R(), 5);
            jo5Var2 = nw7.T(T2.readStrongBinder());
            T2.recycle();
        } catch (RemoteException e2) {
            rjg.b.a(e2, "Unable to call %s on %s.", "getWrappedThis", jmg.class.getSimpleName());
            jo5Var2 = null;
        }
        ii6 ii6Var = lkg.a;
        if (jo5Var != null && jo5Var2 != null) {
            try {
                fngVar = lkg.b(getApplicationContext()).a0(new nw7(this), jo5Var, jo5Var2);
            } catch (RemoteException | mk7 e3) {
                lkg.a.a(e3, "Unable to call %s on %s.", "newReconnectionServiceImpl", glg.class.getSimpleName());
            }
        }
        this.a = fngVar;
        if (fngVar != null) {
            try {
                umg umgVar = (umg) fngVar;
                umgVar.V(umgVar.R(), 1);
            } catch (RemoteException e4) {
                b.a(e4, "Unable to call %s on %s.", "onCreate", fng.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        fng fngVar = this.a;
        if (fngVar != null) {
            try {
                umg umgVar = (umg) fngVar;
                umgVar.V(umgVar.R(), 4);
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onDestroy", fng.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        fng fngVar = this.a;
        if (fngVar != null) {
            try {
                umg umgVar = (umg) fngVar;
                Parcel R = umgVar.R();
                ytg.c(R, intent);
                R.writeInt(i);
                R.writeInt(i2);
                Parcel T = umgVar.T(R, 2);
                int readInt = T.readInt();
                T.recycle();
                return readInt;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onStartCommand", fng.class.getSimpleName());
            }
        }
        return 2;
    }
}
