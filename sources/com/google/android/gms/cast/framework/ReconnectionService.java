package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class ReconnectionService extends Service {
    public static final ki6 b = new ki6("ReconnectionService", null);
    public ykd a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        ykd ykdVar = this.a;
        if (ykdVar != null) {
            try {
                nkd nkdVar = (nkd) ykdVar;
                Parcel R = nkdVar.R();
                srd.c(R, intent);
                Parcel T = nkdVar.T(R, 3);
                IBinder readStrongBinder = T.readStrongBinder();
                T.recycle();
                return readStrongBinder;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onBind", ykd.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        wo5 wo5Var;
        wo5 wo5Var2;
        je1 c = je1.c(this);
        ofa b2 = c.b();
        b2.getClass();
        ykd ykdVar = null;
        try {
            yld yldVar = b2.a;
            Parcel T = yldVar.T(yldVar.R(), 7);
            wo5Var = zv7.T(T.readStrongBinder());
            T.recycle();
        } catch (RemoteException e) {
            ofa.c.a(e, "Unable to call %s on %s.", "getWrappedThis", yld.class.getSimpleName());
            wo5Var = null;
        }
        u2f.e("Must be called from the main thread.");
        ghd ghdVar = c.d;
        ghdVar.getClass();
        try {
            akd akdVar = ghdVar.a;
            Parcel T2 = akdVar.T(akdVar.R(), 5);
            wo5Var2 = zv7.T(T2.readStrongBinder());
            T2.recycle();
        } catch (RemoteException e2) {
            ghd.b.a(e2, "Unable to call %s on %s.", "getWrappedThis", akd.class.getSimpleName());
            wo5Var2 = null;
        }
        ki6 ki6Var = did.a;
        if (wo5Var != null && wo5Var2 != null) {
            try {
                ykdVar = did.b(getApplicationContext()).a0(new zv7(this), wo5Var, wo5Var2);
            } catch (RemoteException | el7 e3) {
                did.a.a(e3, "Unable to call %s on %s.", "newReconnectionServiceImpl", yid.class.getSimpleName());
            }
        }
        this.a = ykdVar;
        if (ykdVar != null) {
            try {
                nkd nkdVar = (nkd) ykdVar;
                nkdVar.V(nkdVar.R(), 1);
            } catch (RemoteException e4) {
                b.a(e4, "Unable to call %s on %s.", "onCreate", ykd.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        ykd ykdVar = this.a;
        if (ykdVar != null) {
            try {
                nkd nkdVar = (nkd) ykdVar;
                nkdVar.V(nkdVar.R(), 4);
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onDestroy", ykd.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ykd ykdVar = this.a;
        if (ykdVar != null) {
            try {
                nkd nkdVar = (nkd) ykdVar;
                Parcel R = nkdVar.R();
                srd.c(R, intent);
                R.writeInt(i);
                R.writeInt(i2);
                Parcel T = nkdVar.T(R, 2);
                int readInt = T.readInt();
                T.recycle();
                return readInt;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onStartCommand", ykd.class.getSimpleName());
            }
        }
        return 2;
    }
}
