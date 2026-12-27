package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class ReconnectionService extends Service {
    public static final lr6 b = new lr6("ReconnectionService", null);
    public olf a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        olf olfVar = this.a;
        if (olfVar != null) {
            try {
                dlf dlfVar = (dlf) olfVar;
                Parcel R = dlfVar.R();
                hsf.c(R, intent);
                Parcel T = dlfVar.T(R, 3);
                IBinder readStrongBinder = T.readStrongBinder();
                T.recycle();
                return readStrongBinder;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onBind", olf.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        cx5 cx5Var;
        cx5 cx5Var2;
        hg1 c = hg1.c(this);
        psa b2 = c.b();
        b2.getClass();
        olf olfVar = null;
        try {
            omf omfVar = b2.a;
            Parcel T = omfVar.T(omfVar.R(), 7);
            cx5Var = v68.T(T.readStrongBinder());
            T.recycle();
        } catch (RemoteException e) {
            psa.c.a(e, "Unable to call %s on %s.", "getWrappedThis", omf.class.getSimpleName());
            cx5Var = null;
        }
        g4h.e("Must be called from the main thread.");
        bif bifVar = c.d;
        bifVar.getClass();
        try {
            skf skfVar = bifVar.a;
            Parcel T2 = skfVar.T(skfVar.R(), 5);
            cx5Var2 = v68.T(T2.readStrongBinder());
            T2.recycle();
        } catch (RemoteException e2) {
            bif.b.a(e2, "Unable to call %s on %s.", "getWrappedThis", skf.class.getSimpleName());
            cx5Var2 = null;
        }
        lr6 lr6Var = vif.a;
        if (cx5Var != null && cx5Var2 != null) {
            try {
                olfVar = vif.b(getApplicationContext()).a0(new v68(this), cx5Var, cx5Var2);
            } catch (RemoteException | qu7 e3) {
                vif.a.a(e3, "Unable to call %s on %s.", "newReconnectionServiceImpl", qjf.class.getSimpleName());
            }
        }
        this.a = olfVar;
        if (olfVar != null) {
            try {
                dlf dlfVar = (dlf) olfVar;
                dlfVar.V(dlfVar.R(), 1);
            } catch (RemoteException e4) {
                b.a(e4, "Unable to call %s on %s.", "onCreate", olf.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        olf olfVar = this.a;
        if (olfVar != null) {
            try {
                dlf dlfVar = (dlf) olfVar;
                dlfVar.V(dlfVar.R(), 4);
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onDestroy", olf.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        olf olfVar = this.a;
        if (olfVar != null) {
            try {
                dlf dlfVar = (dlf) olfVar;
                Parcel R = dlfVar.R();
                hsf.c(R, intent);
                R.writeInt(i);
                R.writeInt(i2);
                Parcel T = dlfVar.T(R, 2);
                int readInt = T.readInt();
                T.recycle();
                return readInt;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onStartCommand", olf.class.getSimpleName());
            }
        }
        return 2;
    }
}
