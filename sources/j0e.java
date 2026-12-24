// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class j0e extends yrd {
    public final a1e Z(qg1 qg1Var, lx5 lx5Var, pyd pydVar) {
        a1e p0eVar;
        Parcel R = R();
        a9e.c(R, qg1Var);
        a9e.d(R, lx5Var);
        a9e.d(R, pydVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = u0e.b;
        if (readStrongBinder == null) {
            p0eVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            p0eVar = queryLocalInterface instanceof a1e ? (a1e) queryLocalInterface : new p0e(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
        }
        T.recycle();
        return p0eVar;
    }

    public final h2e a0(a78 a78Var, lx5 lx5Var, lx5 lx5Var2) {
        h2e w1eVar;
        Parcel R = R();
        a9e.d(R, a78Var);
        a9e.d(R, lx5Var);
        a9e.d(R, lx5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = y1e.b;
        if (readStrongBinder == null) {
            w1eVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            w1eVar = queryLocalInterface instanceof h2e ? (h2e) queryLocalInterface : new w1e(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
        }
        T.recycle();
        return w1eVar;
    }

    public final a3e b0(String str, String str2, pyd pydVar) {
        a3e n2eVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        a9e.d(R, pydVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = w2e.b;
        if (readStrongBinder == null) {
            n2eVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            n2eVar = queryLocalInterface instanceof a3e ? (a3e) queryLocalInterface : new n2e(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
        }
        T.recycle();
        return n2eVar;
    }

    public final laf c0(a78 a78Var, pyd pydVar, int i, int i2) {
        laf ryeVar;
        Parcel R = R();
        a9e.d(R, a78Var);
        a9e.d(R, pydVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(j38.D5);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = x4f.b;
        if (readStrongBinder == null) {
            ryeVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            ryeVar = queryLocalInterface instanceof laf ? (laf) queryLocalInterface : new rye(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return ryeVar;
    }

    public final laf d0(a78 a78Var, a78 a78Var2, pyd pydVar, int i, int i2) {
        laf ryeVar;
        Parcel R = R();
        a9e.d(R, a78Var);
        a9e.d(R, a78Var2);
        a9e.d(R, pydVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(j38.D5);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = x4f.b;
        if (readStrongBinder == null) {
            ryeVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            ryeVar = queryLocalInterface instanceof laf ? (laf) queryLocalInterface : new rye(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return ryeVar;
    }
}
