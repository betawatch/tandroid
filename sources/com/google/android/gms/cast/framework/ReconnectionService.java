package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class ReconnectionService extends Service {
    public static final el6 b = new el6("ReconnectionService", null);
    public wbg a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        wbg wbgVar = this.a;
        if (wbgVar != null) {
            try {
                lbg lbgVar = (lbg) wbgVar;
                Parcel R = lbgVar.R();
                pig.c(R, intent);
                Parcel T = lbgVar.T(R, 3);
                IBinder readStrongBinder = T.readStrongBinder();
                T.recycle();
                return readStrongBinder;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onBind", wbg.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        nr5 nr5Var;
        nr5 nr5Var2;
        ye1 c = ye1.c(this);
        hia b2 = c.b();
        b2.getClass();
        wbg wbgVar = null;
        try {
            wcg wcgVar = b2.a;
            Parcel T = wcgVar.T(wcgVar.R(), 7);
            nr5Var = oz7.T(T.readStrongBinder());
            T.recycle();
        } catch (RemoteException e) {
            hia.c.a(e, "Unable to call %s on %s.", "getWrappedThis", wcg.class.getSimpleName());
            nr5Var = null;
        }
        dvh.e("Must be called from the main thread.");
        i8g i8gVar = c.d;
        i8gVar.getClass();
        try {
            zag zagVar = i8gVar.a;
            Parcel T2 = zagVar.T(zagVar.R(), 5);
            nr5Var2 = oz7.T(T2.readStrongBinder());
            T2.recycle();
        } catch (RemoteException e2) {
            i8g.b.a(e2, "Unable to call %s on %s.", "getWrappedThis", zag.class.getSimpleName());
            nr5Var2 = null;
        }
        el6 el6Var = c9g.a;
        if (nr5Var != null && nr5Var2 != null) {
            try {
                wbgVar = c9g.b(getApplicationContext()).a0(new oz7(this), nr5Var, nr5Var2);
            } catch (RemoteException | nn7 e3) {
                c9g.a.a(e3, "Unable to call %s on %s.", "newReconnectionServiceImpl", x9g.class.getSimpleName());
            }
        }
        this.a = wbgVar;
        if (wbgVar != null) {
            try {
                lbg lbgVar = (lbg) wbgVar;
                lbgVar.V(lbgVar.R(), 1);
            } catch (RemoteException e4) {
                b.a(e4, "Unable to call %s on %s.", "onCreate", wbg.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        wbg wbgVar = this.a;
        if (wbgVar != null) {
            try {
                lbg lbgVar = (lbg) wbgVar;
                lbgVar.V(lbgVar.R(), 4);
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onDestroy", wbg.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        wbg wbgVar = this.a;
        if (wbgVar != null) {
            try {
                lbg lbgVar = (lbg) wbgVar;
                Parcel R = lbgVar.R();
                pig.c(R, intent);
                R.writeInt(i);
                R.writeInt(i2);
                Parcel T = lbgVar.T(R, 2);
                int readInt = T.readInt();
                T.recycle();
                return readInt;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onStartCommand", wbg.class.getSimpleName());
            }
        }
        return 2;
    }
}
