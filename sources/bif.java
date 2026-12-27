// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bif extends p9f {
    public final sif Z(jg1 jg1Var, ax5 ax5Var, hgf hgfVar) {
        sif hifVar;
        Parcel R = R();
        sqf.c(R, jg1Var);
        sqf.d(R, ax5Var);
        sqf.d(R, hgfVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = mif.b;
        if (readStrongBinder == null) {
            hifVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            hifVar = queryLocalInterface instanceof sif ? (sif) queryLocalInterface : new hif(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
        }
        T.recycle();
        return hifVar;
    }

    public final zjf a0(h68 h68Var, ax5 ax5Var, ax5 ax5Var2) {
        zjf ojfVar;
        Parcel R = R();
        sqf.d(R, h68Var);
        sqf.d(R, ax5Var);
        sqf.d(R, ax5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = qjf.b;
        if (readStrongBinder == null) {
            ojfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            ojfVar = queryLocalInterface instanceof zjf ? (zjf) queryLocalInterface : new ojf(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
        }
        T.recycle();
        return ojfVar;
    }

    public final skf b0(String str, String str2, hgf hgfVar) {
        skf fkfVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        sqf.d(R, hgfVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = okf.b;
        if (readStrongBinder == null) {
            fkfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            fkfVar = queryLocalInterface instanceof skf ? (skf) queryLocalInterface : new fkf(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
        }
        T.recycle();
        return fkfVar;
    }

    public final csg c0(h68 h68Var, hgf hgfVar, int i, int i2) {
        csg iggVar;
        Parcel R = R();
        sqf.d(R, h68Var);
        sqf.d(R, hgfVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(q28.D5);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = omg.b;
        if (readStrongBinder == null) {
            iggVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            iggVar = queryLocalInterface instanceof csg ? (csg) queryLocalInterface : new igg(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return iggVar;
    }

    public final csg d0(h68 h68Var, h68 h68Var2, hgf hgfVar, int i, int i2) {
        csg iggVar;
        Parcel R = R();
        sqf.d(R, h68Var);
        sqf.d(R, h68Var2);
        sqf.d(R, hgfVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(q28.D5);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = omg.b;
        if (readStrongBinder == null) {
            iggVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            iggVar = queryLocalInterface instanceof csg ? (csg) queryLocalInterface : new igg(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return iggVar;
    }
}
