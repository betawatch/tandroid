// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class fld extends tcd {
    public final wld Z(ve1 ve1Var, mq5 mq5Var, hjd hjdVar) {
        wld lldVar;
        Parcel R = R();
        ztd.c(R, ve1Var);
        ztd.d(R, mq5Var);
        ztd.d(R, hjdVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = qld.b;
        if (readStrongBinder == null) {
            lldVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            lldVar = queryLocalInterface instanceof wld ? (wld) queryLocalInterface : new lld(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
        }
        T.recycle();
        return lldVar;
    }

    public final fnd a0(hy7 hy7Var, mq5 mq5Var, mq5 mq5Var2) {
        fnd umdVar;
        Parcel R = R();
        ztd.d(R, hy7Var);
        ztd.d(R, mq5Var);
        ztd.d(R, mq5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = wmd.b;
        if (readStrongBinder == null) {
            umdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            umdVar = queryLocalInterface instanceof fnd ? (fnd) queryLocalInterface : new umd(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
        }
        T.recycle();
        return umdVar;
    }

    public final ynd b0(String str, String str2, hjd hjdVar) {
        ynd lndVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        ztd.d(R, hjdVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = und.b;
        if (readStrongBinder == null) {
            lndVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            lndVar = queryLocalInterface instanceof ynd ? (ynd) queryLocalInterface : new lnd(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
        }
        T.recycle();
        return lndVar;
    }

    public final kve c0(hy7 hy7Var, hjd hjdVar, int i, int i2) {
        kve qjeVar;
        Parcel R = R();
        ztd.d(R, hy7Var);
        ztd.d(R, hjdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(ru7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = wpe.b;
        if (readStrongBinder == null) {
            qjeVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            qjeVar = queryLocalInterface instanceof kve ? (kve) queryLocalInterface : new qje(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return qjeVar;
    }

    public final kve d0(hy7 hy7Var, hy7 hy7Var2, hjd hjdVar, int i, int i2) {
        kve qjeVar;
        Parcel R = R();
        ztd.d(R, hy7Var);
        ztd.d(R, hy7Var2);
        ztd.d(R, hjdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(ru7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = wpe.b;
        if (readStrongBinder == null) {
            qjeVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            qjeVar = queryLocalInterface instanceof kve ? (kve) queryLocalInterface : new qje(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return qjeVar;
    }
}
