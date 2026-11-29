package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class ReconnectionService extends Service {
    public static final hg6 b = new hg6("ReconnectionService", null);
    public phd a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        phd phdVar = this.a;
        if (phdVar != null) {
            try {
                ehd ehdVar = (ehd) phdVar;
                Parcel R = ehdVar.R();
                jod.c(R, intent);
                Parcel T = ehdVar.T(R, 3);
                IBinder readStrongBinder = T.readStrongBinder();
                T.recycle();
                return readStrongBinder;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onBind", phd.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        um5 um5Var;
        um5 um5Var2;
        je1 c = je1.c(this);
        uca b2 = c.b();
        b2.getClass();
        phd phdVar = null;
        try {
            pid pidVar = b2.a;
            Parcel T = pidVar.T(pidVar.R(), 7);
            um5Var = gt7.T(T.readStrongBinder());
            T.recycle();
        } catch (RemoteException e) {
            uca.c.a(e, "Unable to call %s on %s.", "getWrappedThis", pid.class.getSimpleName());
            um5Var = null;
        }
        hze.e("Must be called from the main thread.");
        ydd yddVar = c.d;
        yddVar.getClass();
        try {
            sgd sgdVar = yddVar.a;
            Parcel T2 = sgdVar.T(sgdVar.R(), 5);
            um5Var2 = gt7.T(T2.readStrongBinder());
            T2.recycle();
        } catch (RemoteException e2) {
            ydd.b.a(e2, "Unable to call %s on %s.", "getWrappedThis", sgd.class.getSimpleName());
            um5Var2 = null;
        }
        hg6 hg6Var = ved.a;
        if (um5Var != null && um5Var2 != null) {
            try {
                phdVar = ved.b(getApplicationContext()).a0(new gt7(this), um5Var, um5Var2);
            } catch (RemoteException | dj7 e3) {
                ved.a.a(e3, "Unable to call %s on %s.", "newReconnectionServiceImpl", qfd.class.getSimpleName());
            }
        }
        this.a = phdVar;
        if (phdVar != null) {
            try {
                ehd ehdVar = (ehd) phdVar;
                ehdVar.V(ehdVar.R(), 1);
            } catch (RemoteException e4) {
                b.a(e4, "Unable to call %s on %s.", "onCreate", phd.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        phd phdVar = this.a;
        if (phdVar != null) {
            try {
                ehd ehdVar = (ehd) phdVar;
                ehdVar.V(ehdVar.R(), 4);
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onDestroy", phd.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        phd phdVar = this.a;
        if (phdVar != null) {
            try {
                ehd ehdVar = (ehd) phdVar;
                Parcel R = ehdVar.R();
                jod.c(R, intent);
                R.writeInt(i);
                R.writeInt(i2);
                Parcel T = ehdVar.T(R, 2);
                int readInt = T.readInt();
                T.recycle();
                return readInt;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onStartCommand", phd.class.getSimpleName());
            }
        }
        return 2;
    }
}
