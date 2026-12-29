package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class ReconnectionService extends Service {
    public static final zl6 b = new zl6("ReconnectionService", null);
    public qfg a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        qfg qfgVar = this.a;
        if (qfgVar != null) {
            try {
                ffg ffgVar = (ffg) qfgVar;
                Parcel R = ffgVar.R();
                jmg.c(R, intent);
                Parcel T = ffgVar.T(R, 3);
                IBinder readStrongBinder = T.readStrongBinder();
                T.recycle();
                return readStrongBinder;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onBind", qfg.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        pr5 pr5Var;
        pr5 pr5Var2;
        ze1 c = ze1.c(this);
        bka b2 = c.b();
        b2.getClass();
        qfg qfgVar = null;
        try {
            qgg qggVar = b2.a;
            Parcel T = qggVar.T(qggVar.R(), 7);
            pr5Var = u08.T(T.readStrongBinder());
            T.recycle();
        } catch (RemoteException e) {
            bka.c.a(e, "Unable to call %s on %s.", "getWrappedThis", qgg.class.getSimpleName());
            pr5Var = null;
        }
        ryh.e("Must be called from the main thread.");
        ccg ccgVar = c.d;
        ccgVar.getClass();
        try {
            teg tegVar = ccgVar.a;
            Parcel T2 = tegVar.T(tegVar.R(), 5);
            pr5Var2 = u08.T(T2.readStrongBinder());
            T2.recycle();
        } catch (RemoteException e2) {
            ccg.b.a(e2, "Unable to call %s on %s.", "getWrappedThis", teg.class.getSimpleName());
            pr5Var2 = null;
        }
        zl6 zl6Var = wcg.a;
        if (pr5Var != null && pr5Var2 != null) {
            try {
                qfgVar = wcg.b(getApplicationContext()).a0(new u08(this), pr5Var, pr5Var2);
            } catch (RemoteException | so7 e3) {
                wcg.a.a(e3, "Unable to call %s on %s.", "newReconnectionServiceImpl", rdg.class.getSimpleName());
            }
        }
        this.a = qfgVar;
        if (qfgVar != null) {
            try {
                ffg ffgVar = (ffg) qfgVar;
                ffgVar.V(ffgVar.R(), 1);
            } catch (RemoteException e4) {
                b.a(e4, "Unable to call %s on %s.", "onCreate", qfg.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        qfg qfgVar = this.a;
        if (qfgVar != null) {
            try {
                ffg ffgVar = (ffg) qfgVar;
                ffgVar.V(ffgVar.R(), 4);
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onDestroy", qfg.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        qfg qfgVar = this.a;
        if (qfgVar != null) {
            try {
                ffg ffgVar = (ffg) qfgVar;
                Parcel R = ffgVar.R();
                jmg.c(R, intent);
                R.writeInt(i);
                R.writeInt(i2);
                Parcel T = ffgVar.T(R, 2);
                int readInt = T.readInt();
                T.recycle();
                return readInt;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onStartCommand", qfg.class.getSimpleName());
            }
        }
        return 2;
    }
}
