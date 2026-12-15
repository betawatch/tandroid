package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class ReconnectionService extends Service {
    public static final cl6 b = new cl6("ReconnectionService", null);
    public jpd a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        jpd jpdVar = this.a;
        if (jpdVar != null) {
            try {
                yod yodVar = (yod) jpdVar;
                Parcel R = yodVar.R();
                cwd.c(R, intent);
                Parcel T = yodVar.T(R, 3);
                IBinder readStrongBinder = T.readStrongBinder();
                T.recycle();
                return readStrongBinder;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onBind", jpd.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        kr5 kr5Var;
        kr5 kr5Var2;
        we1 c = we1.c(this);
        hja b2 = c.b();
        b2.getClass();
        jpd jpdVar = null;
        try {
            jqd jqdVar = b2.a;
            Parcel T = jqdVar.T(jqdVar.R(), 7);
            kr5Var = iz7.T(T.readStrongBinder());
            T.recycle();
        } catch (RemoteException e) {
            hja.c.a(e, "Unable to call %s on %s.", "getWrappedThis", jqd.class.getSimpleName());
            kr5Var = null;
        }
        l7f.e("Must be called from the main thread.");
        rld rldVar = c.d;
        rldVar.getClass();
        try {
            lod lodVar = rldVar.a;
            Parcel T2 = lodVar.T(lodVar.R(), 5);
            kr5Var2 = iz7.T(T2.readStrongBinder());
            T2.recycle();
        } catch (RemoteException e2) {
            rld.b.a(e2, "Unable to call %s on %s.", "getWrappedThis", lod.class.getSimpleName());
            kr5Var2 = null;
        }
        cl6 cl6Var = omd.a;
        if (kr5Var != null && kr5Var2 != null) {
            try {
                jpdVar = omd.b(getApplicationContext()).a0(new iz7(this), kr5Var, kr5Var2);
            } catch (RemoteException | pn7 e3) {
                omd.a.a(e3, "Unable to call %s on %s.", "newReconnectionServiceImpl", jnd.class.getSimpleName());
            }
        }
        this.a = jpdVar;
        if (jpdVar != null) {
            try {
                yod yodVar = (yod) jpdVar;
                yodVar.V(yodVar.R(), 1);
            } catch (RemoteException e4) {
                b.a(e4, "Unable to call %s on %s.", "onCreate", jpd.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        jpd jpdVar = this.a;
        if (jpdVar != null) {
            try {
                yod yodVar = (yod) jpdVar;
                yodVar.V(yodVar.R(), 4);
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onDestroy", jpd.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        jpd jpdVar = this.a;
        if (jpdVar != null) {
            try {
                yod yodVar = (yod) jpdVar;
                Parcel R = yodVar.R();
                cwd.c(R, intent);
                R.writeInt(i);
                R.writeInt(i2);
                Parcel T = yodVar.T(R, 2);
                int readInt = T.readInt();
                T.recycle();
                return readInt;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "onStartCommand", jpd.class.getSimpleName());
            }
        }
        return 2;
    }
}
