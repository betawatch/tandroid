// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mld extends add {
    public final dmd Z(we1 we1Var, nq5 nq5Var, pjd pjdVar) {
        dmd sldVar;
        Parcel R = R();
        fud.c(R, we1Var);
        fud.d(R, nq5Var);
        fud.d(R, pjdVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = xld.b;
        if (readStrongBinder == null) {
            sldVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            sldVar = queryLocalInterface instanceof dmd ? (dmd) queryLocalInterface : new sld(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
        }
        T.recycle();
        return sldVar;
    }

    public final mnd a0(uy7 uy7Var, nq5 nq5Var, nq5 nq5Var2) {
        mnd bndVar;
        Parcel R = R();
        fud.d(R, uy7Var);
        fud.d(R, nq5Var);
        fud.d(R, nq5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = dnd.b;
        if (readStrongBinder == null) {
            bndVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            bndVar = queryLocalInterface instanceof mnd ? (mnd) queryLocalInterface : new bnd(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
        }
        T.recycle();
        return bndVar;
    }

    public final fod b0(String str, String str2, pjd pjdVar) {
        fod sndVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        fud.d(R, pjdVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = bod.b;
        if (readStrongBinder == null) {
            sndVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            sndVar = queryLocalInterface instanceof fod ? (fod) queryLocalInterface : new snd(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
        }
        T.recycle();
        return sndVar;
    }

    public final sve c0(uy7 uy7Var, pjd pjdVar, int i, int i2) {
        sve xjeVar;
        Parcel R = R();
        fud.d(R, uy7Var);
        fud.d(R, pjdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(dv7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = eqe.b;
        if (readStrongBinder == null) {
            xjeVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            xjeVar = queryLocalInterface instanceof sve ? (sve) queryLocalInterface : new xje(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return xjeVar;
    }

    public final sve d0(uy7 uy7Var, uy7 uy7Var2, pjd pjdVar, int i, int i2) {
        sve xjeVar;
        Parcel R = R();
        fud.d(R, uy7Var);
        fud.d(R, uy7Var2);
        fud.d(R, pjdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(dv7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = eqe.b;
        if (readStrongBinder == null) {
            xjeVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            xjeVar = queryLocalInterface instanceof sve ? (sve) queryLocalInterface : new xje(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return xjeVar;
    }
}
