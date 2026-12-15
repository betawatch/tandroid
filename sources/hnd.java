// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class hnd extends ued {
    public final ynd Z(ze1 ze1Var, jr5 jr5Var, kld kldVar) {
        ynd nndVar;
        Parcel R = R();
        awd.c(R, ze1Var);
        awd.d(R, jr5Var);
        awd.d(R, kldVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = snd.b;
        if (readStrongBinder == null) {
            nndVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            nndVar = queryLocalInterface instanceof ynd ? (ynd) queryLocalInterface : new nnd(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
        }
        T.recycle();
        return nndVar;
    }

    public final hpd a0(hz7 hz7Var, jr5 jr5Var, jr5 jr5Var2) {
        hpd wodVar;
        Parcel R = R();
        awd.d(R, hz7Var);
        awd.d(R, jr5Var);
        awd.d(R, jr5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = yod.b;
        if (readStrongBinder == null) {
            wodVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            wodVar = queryLocalInterface instanceof hpd ? (hpd) queryLocalInterface : new wod(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
        }
        T.recycle();
        return wodVar;
    }

    public final aqd b0(String str, String str2, kld kldVar) {
        aqd npdVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        awd.d(R, kldVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = wpd.b;
        if (readStrongBinder == null) {
            npdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            npdVar = queryLocalInterface instanceof aqd ? (aqd) queryLocalInterface : new npd(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
        }
        T.recycle();
        return npdVar;
    }

    public final nxe c0(hz7 hz7Var, kld kldVar, int i, int i2) {
        nxe tleVar;
        Parcel R = R();
        awd.d(R, hz7Var);
        awd.d(R, kldVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(rv7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = zre.b;
        if (readStrongBinder == null) {
            tleVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            tleVar = queryLocalInterface instanceof nxe ? (nxe) queryLocalInterface : new tle(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return tleVar;
    }

    public final nxe d0(hz7 hz7Var, hz7 hz7Var2, kld kldVar, int i, int i2) {
        nxe tleVar;
        Parcel R = R();
        awd.d(R, hz7Var);
        awd.d(R, hz7Var2);
        awd.d(R, kldVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(rv7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = zre.b;
        if (readStrongBinder == null) {
            tleVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            tleVar = queryLocalInterface instanceof nxe ? (nxe) queryLocalInterface : new tle(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return tleVar;
    }
}
