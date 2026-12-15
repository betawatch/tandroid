// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class lnd extends yed {
    public final cod Z(ze1 ze1Var, mr5 mr5Var, old oldVar) {
        cod rndVar;
        Parcel R = R();
        ewd.c(R, ze1Var);
        ewd.d(R, mr5Var);
        ewd.d(R, oldVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = wnd.b;
        if (readStrongBinder == null) {
            rndVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            rndVar = queryLocalInterface instanceof cod ? (cod) queryLocalInterface : new rnd(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
        }
        T.recycle();
        return rndVar;
    }

    public final lpd a0(kz7 kz7Var, mr5 mr5Var, mr5 mr5Var2) {
        lpd apdVar;
        Parcel R = R();
        ewd.d(R, kz7Var);
        ewd.d(R, mr5Var);
        ewd.d(R, mr5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = cpd.b;
        if (readStrongBinder == null) {
            apdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            apdVar = queryLocalInterface instanceof lpd ? (lpd) queryLocalInterface : new apd(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
        }
        T.recycle();
        return apdVar;
    }

    public final eqd b0(String str, String str2, old oldVar) {
        eqd rpdVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        ewd.d(R, oldVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = aqd.b;
        if (readStrongBinder == null) {
            rpdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            rpdVar = queryLocalInterface instanceof eqd ? (eqd) queryLocalInterface : new rpd(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
        }
        T.recycle();
        return rpdVar;
    }

    public final rxe c0(kz7 kz7Var, old oldVar, int i, int i2) {
        rxe xleVar;
        Parcel R = R();
        ewd.d(R, kz7Var);
        ewd.d(R, oldVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(uv7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = dse.b;
        if (readStrongBinder == null) {
            xleVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            xleVar = queryLocalInterface instanceof rxe ? (rxe) queryLocalInterface : new xle(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return xleVar;
    }

    public final rxe d0(kz7 kz7Var, kz7 kz7Var2, old oldVar, int i, int i2) {
        rxe xleVar;
        Parcel R = R();
        ewd.d(R, kz7Var);
        ewd.d(R, kz7Var2);
        ewd.d(R, oldVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(uv7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = dse.b;
        if (readStrongBinder == null) {
            xleVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            xleVar = queryLocalInterface instanceof rxe ? (rxe) queryLocalInterface : new xle(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return xleVar;
    }
}
