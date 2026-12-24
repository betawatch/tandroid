// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class tqd extends iid {
    public final krd Z(ve1 ve1Var, xr5 xr5Var, wod wodVar) {
        krd zqdVar;
        Parcel R = R();
        ozd.c(R, ve1Var);
        ozd.d(R, xr5Var);
        ozd.d(R, wodVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = erd.b;
        if (readStrongBinder == null) {
            zqdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            zqdVar = queryLocalInterface instanceof krd ? (krd) queryLocalInterface : new zqd(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
        }
        T.recycle();
        return zqdVar;
    }

    public final tsd a0(o08 o08Var, xr5 xr5Var, xr5 xr5Var2) {
        tsd isdVar;
        Parcel R = R();
        ozd.d(R, o08Var);
        ozd.d(R, xr5Var);
        ozd.d(R, xr5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = ksd.b;
        if (readStrongBinder == null) {
            isdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            isdVar = queryLocalInterface instanceof tsd ? (tsd) queryLocalInterface : new isd(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
        }
        T.recycle();
        return isdVar;
    }

    public final mtd b0(String str, String str2, wod wodVar) {
        mtd zsdVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        ozd.d(R, wodVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = itd.b;
        if (readStrongBinder == null) {
            zsdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            zsdVar = queryLocalInterface instanceof mtd ? (mtd) queryLocalInterface : new zsd(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
        }
        T.recycle();
        return zsdVar;
    }

    public final z0f c0(o08 o08Var, wod wodVar, int i, int i2) {
        z0f fpeVar;
        Parcel R = R();
        ozd.d(R, o08Var);
        ozd.d(R, wodVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(xw7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = lve.b;
        if (readStrongBinder == null) {
            fpeVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            fpeVar = queryLocalInterface instanceof z0f ? (z0f) queryLocalInterface : new fpe(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return fpeVar;
    }

    public final z0f d0(o08 o08Var, o08 o08Var2, wod wodVar, int i, int i2) {
        z0f fpeVar;
        Parcel R = R();
        ozd.d(R, o08Var);
        ozd.d(R, o08Var2);
        ozd.d(R, wodVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(xw7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = lve.b;
        if (readStrongBinder == null) {
            fpeVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            fpeVar = queryLocalInterface instanceof z0f ? (z0f) queryLocalInterface : new fpe(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return fpeVar;
    }
}
