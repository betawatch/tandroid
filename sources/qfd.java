// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class qfd extends e7d {
    public final hgd Z(me1 me1Var, um5 um5Var, tdd tddVar) {
        hgd wfdVar;
        Parcel R = R();
        jod.c(R, me1Var);
        jod.d(R, um5Var);
        jod.d(R, tddVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = bgd.b;
        if (readStrongBinder == null) {
            wfdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            wfdVar = queryLocalInterface instanceof hgd ? (hgd) queryLocalInterface : new wfd(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
        }
        T.recycle();
        return wfdVar;
    }

    public final phd a0(gt7 gt7Var, um5 um5Var, um5 um5Var2) {
        phd ehdVar;
        Parcel R = R();
        jod.d(R, gt7Var);
        jod.d(R, um5Var);
        jod.d(R, um5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = ghd.b;
        if (readStrongBinder == null) {
            ehdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            ehdVar = queryLocalInterface instanceof phd ? (phd) queryLocalInterface : new ehd(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
        }
        T.recycle();
        return ehdVar;
    }

    public final iid b0(String str, String str2, tdd tddVar) {
        iid vhdVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        jod.d(R, tddVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = eid.b;
        if (readStrongBinder == null) {
            vhdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            vhdVar = queryLocalInterface instanceof iid ? (iid) queryLocalInterface : new vhd(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
        }
        T.recycle();
        return vhdVar;
    }

    public final xpe c0(gt7 gt7Var, tdd tddVar, int i, int i2) {
        xpe ceeVar;
        Parcel R = R();
        jod.d(R, gt7Var);
        jod.d(R, tddVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(op7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = jke.b;
        if (readStrongBinder == null) {
            ceeVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            ceeVar = queryLocalInterface instanceof xpe ? (xpe) queryLocalInterface : new cee(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return ceeVar;
    }

    public final xpe d0(gt7 gt7Var, gt7 gt7Var2, tdd tddVar, int i, int i2) {
        xpe ceeVar;
        Parcel R = R();
        jod.d(R, gt7Var);
        jod.d(R, gt7Var2);
        jod.d(R, tddVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(op7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = jke.b;
        if (readStrongBinder == null) {
            ceeVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            ceeVar = queryLocalInterface instanceof xpe ? (xpe) queryLocalInterface : new cee(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return ceeVar;
    }
}
