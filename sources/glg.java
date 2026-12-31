// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class glg extends ycg {
    public final xlg Z(ne1 ne1Var, jo5 jo5Var, mjg mjgVar) {
        xlg mlgVar;
        Parcel R = R();
        ytg.c(R, ne1Var);
        ytg.d(R, jo5Var);
        ytg.d(R, mjgVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = rlg.b;
        if (readStrongBinder == null) {
            mlgVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            mlgVar = queryLocalInterface instanceof xlg ? (xlg) queryLocalInterface : new mlg(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
        }
        T.recycle();
        return mlgVar;
    }

    public final fng a0(nw7 nw7Var, jo5 jo5Var, jo5 jo5Var2) {
        fng umgVar;
        Parcel R = R();
        ytg.d(R, nw7Var);
        ytg.d(R, jo5Var);
        ytg.d(R, jo5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = wmg.b;
        if (readStrongBinder == null) {
            umgVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            umgVar = queryLocalInterface instanceof fng ? (fng) queryLocalInterface : new umg(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
        }
        T.recycle();
        return umgVar;
    }

    public final yng b0(String str, String str2, mjg mjgVar) {
        yng lngVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        ytg.d(R, mjgVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = ung.b;
        if (readStrongBinder == null) {
            lngVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            lngVar = queryLocalInterface instanceof yng ? (yng) queryLocalInterface : new lng(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
        }
        T.recycle();
        return lngVar;
    }

    public final gvh c0(nw7 nw7Var, mjg mjgVar, int i, int i2) {
        gvh njhVar;
        Parcel R = R();
        ytg.d(R, nw7Var);
        ytg.d(R, mjgVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(ws7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = sph.b;
        if (readStrongBinder == null) {
            njhVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            njhVar = queryLocalInterface instanceof gvh ? (gvh) queryLocalInterface : new njh(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return njhVar;
    }

    public final gvh d0(nw7 nw7Var, nw7 nw7Var2, mjg mjgVar, int i, int i2) {
        gvh njhVar;
        Parcel R = R();
        ytg.d(R, nw7Var);
        ytg.d(R, nw7Var2);
        ytg.d(R, mjgVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(ws7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = sph.b;
        if (readStrongBinder == null) {
            njhVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            njhVar = queryLocalInterface instanceof gvh ? (gvh) queryLocalInterface : new njh(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return njhVar;
    }
}
