package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class ReconnectionService extends Service {
    public static final ek6 b = new ek6("ReconnectionService", null);
    public mnd a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        mnd mndVar = this.a;
        if (mndVar != null) {
            try {
                bnd bndVar = (bnd) mndVar;
                Parcel R = bndVar.R();
                fud.c(R, intent);
                Parcel T = bndVar.T(R, 3);
                IBinder readStrongBinder = T.readStrongBinder();
                T.recycle();
                return readStrongBinder;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onBind", mnd.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        nq5 nq5Var;
        nq5 nq5Var2;
        te1 c = te1.c(this);
        bia b2 = c.b();
        b2.getClass();
        mnd mndVar = null;
        try {
            mod modVar = b2.a;
            Parcel T = modVar.T(modVar.R(), 7);
            nq5Var = uy7.T(T.readStrongBinder());
            T.recycle();
        } catch (RemoteException e) {
            bia.c.a(e, "Unable to call %s on %s.", "getWrappedThis", mod.class.getSimpleName());
            nq5Var = null;
        }
        o5f.e("Must be called from the main thread.");
        ujd ujdVar = c.d;
        ujdVar.getClass();
        try {
            omd omdVar = ujdVar.a;
            Parcel T2 = omdVar.T(omdVar.R(), 5);
            nq5Var2 = uy7.T(T2.readStrongBinder());
            T2.recycle();
        } catch (RemoteException e2) {
            ujd.b.a(e2, "Unable to call %s on %s.", "getWrappedThis", omd.class.getSimpleName());
            nq5Var2 = null;
        }
        ek6 ek6Var = rkd.a;
        if (nq5Var != null && nq5Var2 != null) {
            try {
                mndVar = rkd.b(getApplicationContext()).a0(new uy7(this), nq5Var, nq5Var2);
            } catch (RemoteException | bn7 e3) {
                rkd.a.a(e3, "Unable to call %s on %s.", "newReconnectionServiceImpl", mld.class.getSimpleName());
            }
        }
        this.a = mndVar;
        if (mndVar != null) {
            try {
                bnd bndVar = (bnd) mndVar;
                bndVar.V(bndVar.R(), 1);
            } catch (RemoteException e4) {
                b.a(e4, "Unable to call %s on %s.", "onCreate", mnd.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        mnd mndVar = this.a;
        if (mndVar != null) {
            try {
                bnd bndVar = (bnd) mndVar;
                bndVar.V(bndVar.R(), 4);
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onDestroy", mnd.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        mnd mndVar = this.a;
        if (mndVar != null) {
            try {
                bnd bndVar = (bnd) mndVar;
                Parcel R = bndVar.R();
                fud.c(R, intent);
                R.writeInt(i);
                R.writeInt(i2);
                Parcel T = bndVar.T(R, 2);
                int readInt = T.readInt();
                T.recycle();
                return readInt;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onStartCommand", mnd.class.getSimpleName());
            }
        }
        return 2;
    }
}
