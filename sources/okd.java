// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class okd extends bcd {
    public final fld Z(me1 me1Var, dp5 dp5Var, qid qidVar) {
        fld ukdVar;
        Parcel R = R();
        itd.c(R, me1Var);
        itd.d(R, dp5Var);
        itd.d(R, qidVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = zkd.b;
        if (readStrongBinder == null) {
            ukdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            ukdVar = queryLocalInterface instanceof fld ? (fld) queryLocalInterface : new ukd(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
        }
        T.recycle();
        return ukdVar;
    }

    public final omd a0(ix7 ix7Var, dp5 dp5Var, dp5 dp5Var2) {
        omd dmdVar;
        Parcel R = R();
        itd.d(R, ix7Var);
        itd.d(R, dp5Var);
        itd.d(R, dp5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = fmd.b;
        if (readStrongBinder == null) {
            dmdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            dmdVar = queryLocalInterface instanceof omd ? (omd) queryLocalInterface : new dmd(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
        }
        T.recycle();
        return dmdVar;
    }

    public final hnd b0(String str, String str2, qid qidVar) {
        hnd umdVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        itd.d(R, qidVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = dnd.b;
        if (readStrongBinder == null) {
            umdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            umdVar = queryLocalInterface instanceof hnd ? (hnd) queryLocalInterface : new umd(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
        }
        T.recycle();
        return umdVar;
    }

    public final uue c0(ix7 ix7Var, qid qidVar, int i, int i2) {
        uue zieVar;
        Parcel R = R();
        itd.d(R, ix7Var);
        itd.d(R, qidVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(rt7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = fpe.b;
        if (readStrongBinder == null) {
            zieVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            zieVar = queryLocalInterface instanceof uue ? (uue) queryLocalInterface : new zie(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return zieVar;
    }

    public final uue d0(ix7 ix7Var, ix7 ix7Var2, qid qidVar, int i, int i2) {
        uue zieVar;
        Parcel R = R();
        itd.d(R, ix7Var);
        itd.d(R, ix7Var2);
        itd.d(R, qidVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(rt7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = fpe.b;
        if (readStrongBinder == null) {
            zieVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            zieVar = queryLocalInterface instanceof uue ? (uue) queryLocalInterface : new zie(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return zieVar;
    }
}
