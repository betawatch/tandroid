package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class ReconnectionService extends Service {
    public static final ui6 b = new ui6("ReconnectionService", null);
    public omd a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        omd omdVar = this.a;
        if (omdVar != null) {
            try {
                dmd dmdVar = (dmd) omdVar;
                Parcel R = dmdVar.R();
                itd.c(R, intent);
                Parcel T = dmdVar.T(R, 3);
                IBinder readStrongBinder = T.readStrongBinder();
                T.recycle();
                return readStrongBinder;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onBind", omd.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        dp5 dp5Var;
        dp5 dp5Var2;
        je1 c = je1.c(this);
        vga b2 = c.b();
        b2.getClass();
        omd omdVar = null;
        try {
            ond ondVar = b2.a;
            Parcel T = ondVar.T(ondVar.R(), 7);
            dp5Var = ix7.T(T.readStrongBinder());
            T.recycle();
        } catch (RemoteException e) {
            vga.c.a(e, "Unable to call %s on %s.", "getWrappedThis", ond.class.getSimpleName());
            dp5Var = null;
        }
        n4f.e("Must be called from the main thread.");
        vid vidVar = c.d;
        vidVar.getClass();
        try {
            qld qldVar = vidVar.a;
            Parcel T2 = qldVar.T(qldVar.R(), 5);
            dp5Var2 = ix7.T(T2.readStrongBinder());
            T2.recycle();
        } catch (RemoteException e2) {
            vid.b.a(e2, "Unable to call %s on %s.", "getWrappedThis", qld.class.getSimpleName());
            dp5Var2 = null;
        }
        ui6 ui6Var = sjd.a;
        if (dp5Var != null && dp5Var2 != null) {
            try {
                omdVar = sjd.b(getApplicationContext()).a0(new ix7(this), dp5Var, dp5Var2);
            } catch (RemoteException | pl7 e3) {
                sjd.a.a(e3, "Unable to call %s on %s.", "newReconnectionServiceImpl", okd.class.getSimpleName());
            }
        }
        this.a = omdVar;
        if (omdVar != null) {
            try {
                dmd dmdVar = (dmd) omdVar;
                dmdVar.V(dmdVar.R(), 1);
            } catch (RemoteException e4) {
                b.a(e4, "Unable to call %s on %s.", "onCreate", omd.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        omd omdVar = this.a;
        if (omdVar != null) {
            try {
                dmd dmdVar = (dmd) omdVar;
                dmdVar.V(dmdVar.R(), 4);
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onDestroy", omd.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        omd omdVar = this.a;
        if (omdVar != null) {
            try {
                dmd dmdVar = (dmd) omdVar;
                Parcel R = dmdVar.R();
                itd.c(R, intent);
                R.writeInt(i);
                R.writeInt(i2);
                Parcel T = dmdVar.T(R, 2);
                int readInt = T.readInt();
                T.recycle();
                return readInt;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onStartCommand", omd.class.getSimpleName());
            }
        }
        return 2;
    }
}
