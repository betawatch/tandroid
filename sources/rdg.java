// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class rdg extends i5g {
    public final ieg Z(cf1 cf1Var, pr5 pr5Var, xbg xbgVar) {
        ieg xdgVar;
        Parcel R = R();
        jmg.c(R, cf1Var);
        jmg.d(R, pr5Var);
        jmg.d(R, xbgVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = ceg.b;
        if (readStrongBinder == null) {
            xdgVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            xdgVar = queryLocalInterface instanceof ieg ? (ieg) queryLocalInterface : new xdg(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
        }
        T.recycle();
        return xdgVar;
    }

    public final qfg a0(u08 u08Var, pr5 pr5Var, pr5 pr5Var2) {
        qfg ffgVar;
        Parcel R = R();
        jmg.d(R, u08Var);
        jmg.d(R, pr5Var);
        jmg.d(R, pr5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = hfg.b;
        if (readStrongBinder == null) {
            ffgVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            ffgVar = queryLocalInterface instanceof qfg ? (qfg) queryLocalInterface : new ffg(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
        }
        T.recycle();
        return ffgVar;
    }

    public final jgg b0(String str, String str2, xbg xbgVar) {
        jgg wfgVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        jmg.d(R, xbgVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = fgg.b;
        if (readStrongBinder == null) {
            wfgVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            wfgVar = queryLocalInterface instanceof jgg ? (jgg) queryLocalInterface : new wfg(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
        }
        T.recycle();
        return wfgVar;
    }

    public final snh c0(u08 u08Var, xbg xbgVar, int i, int i2) {
        snh zbhVar;
        Parcel R = R();
        jmg.d(R, u08Var);
        jmg.d(R, xbgVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(ex7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = eih.b;
        if (readStrongBinder == null) {
            zbhVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            zbhVar = queryLocalInterface instanceof snh ? (snh) queryLocalInterface : new zbh(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return zbhVar;
    }

    public final snh d0(u08 u08Var, u08 u08Var2, xbg xbgVar, int i, int i2) {
        snh zbhVar;
        Parcel R = R();
        jmg.d(R, u08Var);
        jmg.d(R, u08Var2);
        jmg.d(R, xbgVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(ex7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = eih.b;
        if (readStrongBinder == null) {
            zbhVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            zbhVar = queryLocalInterface instanceof snh ? (snh) queryLocalInterface : new zbh(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return zbhVar;
    }
}
