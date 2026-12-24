// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class lce extends iid {
    public final nud Z() {
        nud nudVar;
        Parcel Q = Q(R(), 4);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            nudVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            nudVar = queryLocalInterface instanceof nud ? (nud) queryLocalInterface : new nud(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", (byte) 6);
        }
        Q.recycle();
        return nudVar;
    }

    public final mff a0(o08 o08Var) {
        mff mffVar;
        Parcel R = R();
        xzd.c(R, o08Var);
        R.writeInt(0);
        Parcel Q = Q(R, 3);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            mffVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            mffVar = queryLocalInterface instanceof mff ? (mff) queryLocalInterface : new mff(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", (byte) 6);
        }
        Q.recycle();
        return mffVar;
    }

    public final r0f b0() {
        r0f bpeVar;
        Parcel Q = Q(R(), 5);
        IBinder readStrongBinder = Q.readStrongBinder();
        int i = eve.b;
        if (readStrongBinder == null) {
            bpeVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            bpeVar = queryLocalInterface instanceof r0f ? (r0f) queryLocalInterface : new bpe(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", (byte) 6);
        }
        Q.recycle();
        return bpeVar;
    }
}
