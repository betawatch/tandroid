package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class ReconnectionService extends Service {
    public static final ph6 b = new ph6("ReconnectionService", null);
    public yjd a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        yjd yjdVar = this.a;
        if (yjdVar != null) {
            try {
                njd njdVar = (njd) yjdVar;
                Parcel R = njdVar.R();
                sqd.c(R, intent);
                Parcel T = njdVar.T(R, 3);
                IBinder readStrongBinder = T.readStrongBinder();
                T.recycle();
                return readStrongBinder;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onBind", yjd.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        bo5 bo5Var;
        bo5 bo5Var2;
        wd1 c = wd1.c(this);
        yea b2 = c.b();
        b2.getClass();
        yjd yjdVar = null;
        try {
            ykd ykdVar = b2.a;
            Parcel T = ykdVar.T(ykdVar.R(), 7);
            bo5Var = iv7.T(T.readStrongBinder());
            T.recycle();
        } catch (RemoteException e) {
            yea.c.a(e, "Unable to call %s on %s.", "getWrappedThis", ykd.class.getSimpleName());
            bo5Var = null;
        }
        w1f.e("Must be called from the main thread.");
        hgd hgdVar = c.d;
        hgdVar.getClass();
        try {
            bjd bjdVar = hgdVar.a;
            Parcel T2 = bjdVar.T(bjdVar.R(), 5);
            bo5Var2 = iv7.T(T2.readStrongBinder());
            T2.recycle();
        } catch (RemoteException e2) {
            hgd.b.a(e2, "Unable to call %s on %s.", "getWrappedThis", bjd.class.getSimpleName());
            bo5Var2 = null;
        }
        ph6 ph6Var = ehd.a;
        if (bo5Var != null && bo5Var2 != null) {
            try {
                yjdVar = ehd.b(getApplicationContext()).a0(new iv7(this), bo5Var, bo5Var2);
            } catch (RemoteException | lk7 e3) {
                ehd.a.a(e3, "Unable to call %s on %s.", "newReconnectionServiceImpl", zhd.class.getSimpleName());
            }
        }
        this.a = yjdVar;
        if (yjdVar != null) {
            try {
                njd njdVar = (njd) yjdVar;
                njdVar.V(njdVar.R(), 1);
            } catch (RemoteException e4) {
                b.a(e4, "Unable to call %s on %s.", "onCreate", yjd.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        yjd yjdVar = this.a;
        if (yjdVar != null) {
            try {
                njd njdVar = (njd) yjdVar;
                njdVar.V(njdVar.R(), 4);
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onDestroy", yjd.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        yjd yjdVar = this.a;
        if (yjdVar != null) {
            try {
                njd njdVar = (njd) yjdVar;
                Parcel R = njdVar.R();
                sqd.c(R, intent);
                R.writeInt(i);
                R.writeInt(i2);
                Parcel T = njdVar.T(R, 2);
                int readInt = T.readInt();
                T.recycle();
                return readInt;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onStartCommand", yjd.class.getSimpleName());
            }
        }
        return 2;
    }
}
