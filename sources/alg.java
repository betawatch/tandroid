// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class alg extends ucg {
    public final rlg Z(he1 he1Var, lm5 lm5Var, gjg gjgVar) {
        rlg glgVar;
        Parcel R = R();
        rtg.c(R, he1Var);
        rtg.d(R, lm5Var);
        rtg.d(R, gjgVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = llg.b;
        if (readStrongBinder == null) {
            glgVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            glgVar = queryLocalInterface instanceof rlg ? (rlg) queryLocalInterface : new glg(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
        }
        T.recycle();
        return glgVar;
    }

    public final ang a0(xt7 xt7Var, lm5 lm5Var, lm5 lm5Var2) {
        ang pmgVar;
        Parcel R = R();
        rtg.d(R, xt7Var);
        rtg.d(R, lm5Var);
        rtg.d(R, lm5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = rmg.b;
        if (readStrongBinder == null) {
            pmgVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            pmgVar = queryLocalInterface instanceof ang ? (ang) queryLocalInterface : new pmg(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
        }
        T.recycle();
        return pmgVar;
    }

    public final tng b0(String str, String str2, gjg gjgVar) {
        tng gngVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        rtg.d(R, gjgVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = png.b;
        if (readStrongBinder == null) {
            gngVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            gngVar = queryLocalInterface instanceof tng ? (tng) queryLocalInterface : new gng(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
        }
        T.recycle();
        return gngVar;
    }

    public final zuh c0(xt7 xt7Var, gjg gjgVar, int i, int i2) {
        zuh gjhVar;
        Parcel R = R();
        rtg.d(R, xt7Var);
        rtg.d(R, gjgVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(jq7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = lph.b;
        if (readStrongBinder == null) {
            gjhVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            gjhVar = queryLocalInterface instanceof zuh ? (zuh) queryLocalInterface : new gjh(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return gjhVar;
    }

    public final zuh d0(xt7 xt7Var, xt7 xt7Var2, gjg gjgVar, int i, int i2) {
        zuh gjhVar;
        Parcel R = R();
        rtg.d(R, xt7Var);
        rtg.d(R, xt7Var2);
        rtg.d(R, gjgVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(jq7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = lph.b;
        if (readStrongBinder == null) {
            gjhVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            gjhVar = queryLocalInterface instanceof zuh ? (zuh) queryLocalInterface : new gjh(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return gjhVar;
    }
}
