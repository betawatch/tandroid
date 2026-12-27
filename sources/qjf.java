// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qjf extends ebf {
    public final hkf Z(kg1 kg1Var, cx5 cx5Var, whf whfVar) {
        hkf wjfVar;
        Parcel R = R();
        hsf.c(R, kg1Var);
        hsf.d(R, cx5Var);
        hsf.d(R, whfVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = bkf.b;
        if (readStrongBinder == null) {
            wjfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            wjfVar = queryLocalInterface instanceof hkf ? (hkf) queryLocalInterface : new wjf(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
        }
        T.recycle();
        return wjfVar;
    }

    public final olf a0(v68 v68Var, cx5 cx5Var, cx5 cx5Var2) {
        olf dlfVar;
        Parcel R = R();
        hsf.d(R, v68Var);
        hsf.d(R, cx5Var);
        hsf.d(R, cx5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = flf.b;
        if (readStrongBinder == null) {
            dlfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            dlfVar = queryLocalInterface instanceof olf ? (olf) queryLocalInterface : new dlf(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
        }
        T.recycle();
        return dlfVar;
    }

    public final hmf b0(String str, String str2, whf whfVar) {
        hmf ulfVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        hsf.d(R, whfVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = dmf.b;
        if (readStrongBinder == null) {
            ulfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            ulfVar = queryLocalInterface instanceof hmf ? (hmf) queryLocalInterface : new ulf(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
        }
        T.recycle();
        return ulfVar;
    }

    public final rtg c0(v68 v68Var, whf whfVar, int i, int i2) {
        rtg xhgVar;
        Parcel R = R();
        hsf.d(R, v68Var);
        hsf.d(R, whfVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(e38.D5);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = dog.b;
        if (readStrongBinder == null) {
            xhgVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            xhgVar = queryLocalInterface instanceof rtg ? (rtg) queryLocalInterface : new xhg(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return xhgVar;
    }

    public final rtg d0(v68 v68Var, v68 v68Var2, whf whfVar, int i, int i2) {
        rtg xhgVar;
        Parcel R = R();
        hsf.d(R, v68Var);
        hsf.d(R, v68Var2);
        hsf.d(R, whfVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(e38.D5);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = dog.b;
        if (readStrongBinder == null) {
            xhgVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            xhgVar = queryLocalInterface instanceof rtg ? (rtg) queryLocalInterface : new xhg(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return xhgVar;
    }
}
