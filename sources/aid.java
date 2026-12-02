// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class aid extends o9d {
    public final rid Z(zd1 zd1Var, ao5 ao5Var, dgd dgdVar) {
        rid gidVar;
        Parcel R = R();
        tqd.c(R, zd1Var);
        tqd.d(R, ao5Var);
        tqd.d(R, dgdVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = lid.b;
        if (readStrongBinder == null) {
            gidVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            gidVar = queryLocalInterface instanceof rid ? (rid) queryLocalInterface : new gid(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
        }
        T.recycle();
        return gidVar;
    }

    public final zjd a0(jv7 jv7Var, ao5 ao5Var, ao5 ao5Var2) {
        zjd ojdVar;
        Parcel R = R();
        tqd.d(R, jv7Var);
        tqd.d(R, ao5Var);
        tqd.d(R, ao5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = qjd.b;
        if (readStrongBinder == null) {
            ojdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            ojdVar = queryLocalInterface instanceof zjd ? (zjd) queryLocalInterface : new ojd(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
        }
        T.recycle();
        return ojdVar;
    }

    public final skd b0(String str, String str2, dgd dgdVar) {
        skd fkdVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        tqd.d(R, dgdVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = okd.b;
        if (readStrongBinder == null) {
            fkdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            fkdVar = queryLocalInterface instanceof skd ? (skd) queryLocalInterface : new fkd(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
        }
        T.recycle();
        return fkdVar;
    }

    public final gse c0(jv7 jv7Var, dgd dgdVar, int i, int i2) {
        gse mgeVar;
        Parcel R = R();
        tqd.d(R, jv7Var);
        tqd.d(R, dgdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(or7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = sme.b;
        if (readStrongBinder == null) {
            mgeVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            mgeVar = queryLocalInterface instanceof gse ? (gse) queryLocalInterface : new mge(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return mgeVar;
    }

    public final gse d0(jv7 jv7Var, jv7 jv7Var2, dgd dgdVar, int i, int i2) {
        gse mgeVar;
        Parcel R = R();
        tqd.d(R, jv7Var);
        tqd.d(R, jv7Var2);
        tqd.d(R, dgdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(or7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = sme.b;
        if (readStrongBinder == null) {
            mgeVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            mgeVar = queryLocalInterface instanceof gse ? (gse) queryLocalInterface : new mge(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return mgeVar;
    }
}
