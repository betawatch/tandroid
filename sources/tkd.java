// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tkd extends hcd {
    public final kld Z(re1 re1Var, jp5 jp5Var, wid widVar) {
        kld zkdVar;
        Parcel R = R();
        ntd.c(R, re1Var);
        ntd.d(R, jp5Var);
        ntd.d(R, widVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = eld.b;
        if (readStrongBinder == null) {
            zkdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            zkdVar = queryLocalInterface instanceof kld ? (kld) queryLocalInterface : new zkd(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
        }
        T.recycle();
        return zkdVar;
    }

    public final tmd a0(px7 px7Var, jp5 jp5Var, jp5 jp5Var2) {
        tmd imdVar;
        Parcel R = R();
        ntd.d(R, px7Var);
        ntd.d(R, jp5Var);
        ntd.d(R, jp5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = kmd.b;
        if (readStrongBinder == null) {
            imdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            imdVar = queryLocalInterface instanceof tmd ? (tmd) queryLocalInterface : new imd(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
        }
        T.recycle();
        return imdVar;
    }

    public final mnd b0(String str, String str2, wid widVar) {
        mnd zmdVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        ntd.d(R, widVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = ind.b;
        if (readStrongBinder == null) {
            zmdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            zmdVar = queryLocalInterface instanceof mnd ? (mnd) queryLocalInterface : new zmd(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
        }
        T.recycle();
        return zmdVar;
    }

    public final zue c0(px7 px7Var, wid widVar, int i, int i2) {
        zue ejeVar;
        Parcel R = R();
        ntd.d(R, px7Var);
        ntd.d(R, widVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(yt7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = lpe.b;
        if (readStrongBinder == null) {
            ejeVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            ejeVar = queryLocalInterface instanceof zue ? (zue) queryLocalInterface : new eje(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return ejeVar;
    }

    public final zue d0(px7 px7Var, px7 px7Var2, wid widVar, int i, int i2) {
        zue ejeVar;
        Parcel R = R();
        ntd.d(R, px7Var);
        ntd.d(R, px7Var2);
        ntd.d(R, widVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(yt7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = lpe.b;
        if (readStrongBinder == null) {
            ejeVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            ejeVar = queryLocalInterface instanceof zue ? (zue) queryLocalInterface : new eje(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return ejeVar;
    }
}
