// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class efd extends s6d {
    public final vfd Z(nd1 nd1Var, zl5 zl5Var, hdd hddVar) {
        vfd kfdVar;
        Parcel R = R();
        xnd.c(R, nd1Var);
        xnd.d(R, zl5Var);
        xnd.d(R, hddVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = pfd.b;
        if (readStrongBinder == null) {
            kfdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            kfdVar = queryLocalInterface instanceof vfd ? (vfd) queryLocalInterface : new kfd(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
        }
        T.recycle();
        return kfdVar;
    }

    public final dhd a0(ws7 ws7Var, zl5 zl5Var, zl5 zl5Var2) {
        dhd sgdVar;
        Parcel R = R();
        xnd.d(R, ws7Var);
        xnd.d(R, zl5Var);
        xnd.d(R, zl5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = ugd.b;
        if (readStrongBinder == null) {
            sgdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            sgdVar = queryLocalInterface instanceof dhd ? (dhd) queryLocalInterface : new sgd(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
        }
        T.recycle();
        return sgdVar;
    }

    public final whd b0(String str, String str2, hdd hddVar) {
        whd jhdVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        xnd.d(R, hddVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = shd.b;
        if (readStrongBinder == null) {
            jhdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            jhdVar = queryLocalInterface instanceof whd ? (whd) queryLocalInterface : new jhd(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
        }
        T.recycle();
        return jhdVar;
    }

    public final lpe c0(ws7 ws7Var, hdd hddVar, int i, int i2) {
        lpe odeVar;
        Parcel R = R();
        xnd.d(R, ws7Var);
        xnd.d(R, hddVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(ep7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = wje.b;
        if (readStrongBinder == null) {
            odeVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            odeVar = queryLocalInterface instanceof lpe ? (lpe) queryLocalInterface : new ode(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return odeVar;
    }

    public final lpe d0(ws7 ws7Var, ws7 ws7Var2, hdd hddVar, int i, int i2) {
        lpe odeVar;
        Parcel R = R();
        xnd.d(R, ws7Var);
        xnd.d(R, ws7Var2);
        xnd.d(R, hddVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(ep7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = wje.b;
        if (readStrongBinder == null) {
            odeVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            odeVar = queryLocalInterface instanceof lpe ? (lpe) queryLocalInterface : new ode(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return odeVar;
    }
}
