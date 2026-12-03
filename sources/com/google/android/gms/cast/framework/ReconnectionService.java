package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class ReconnectionService extends Service {
    public static final ii6 b = new ii6("ReconnectionService", null);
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
        uo5 uo5Var;
        uo5 uo5Var2;
        ie1 c = ie1.c(this);
        nfa b2 = c.b();
        b2.getClass();
        ykd ykdVar = null;
        try {
            yld yldVar = b2.a;
            Parcel T = yldVar.T(yldVar.R(), 7);
            uo5Var = yv7.T(T.readStrongBinder());
            T.recycle();
        } catch (RemoteException e) {
            nfa.c.a(e, "Unable to call %s on %s.", "getWrappedThis", yld.class.getSimpleName());
            uo5Var = null;
        }
        u2f.e("Must be called from the main thread.");
        ghd ghdVar = c.d;
        ghdVar.getClass();
        try {
            akd akdVar = ghdVar.a;
            Parcel T2 = akdVar.T(akdVar.R(), 5);
            uo5Var2 = yv7.T(T2.readStrongBinder());
            T2.recycle();
        } catch (RemoteException e2) {
            ghd.b.a(e2, "Unable to call %s on %s.", "getWrappedThis", akd.class.getSimpleName());
            uo5Var2 = null;
        }
        ii6 ii6Var = did.a;
        if (uo5Var != null && uo5Var2 != null) {
            try {
                ykdVar = did.b(getApplicationContext()).a0(new yv7(this), uo5Var, uo5Var2);
            } catch (RemoteException | dl7 e3) {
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
