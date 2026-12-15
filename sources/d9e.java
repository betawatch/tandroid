// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class d9e extends yed {
    public final frd Z() {
        frd frdVar;
        Parcel Q = Q(R(), 4);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            frdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            frdVar = queryLocalInterface instanceof frd ? (frd) queryLocalInterface : new frd(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", (byte) 6);
        }
        Q.recycle();
        return frdVar;
    }

    public final ecf a0(kz7 kz7Var) {
        ecf ecfVar;
        Parcel R = R();
        nwd.c(R, kz7Var);
        R.writeInt(0);
        Parcel Q = Q(R, 3);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            ecfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            ecfVar = queryLocalInterface instanceof ecf ? (ecf) queryLocalInterface : new ecf(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", (byte) 6);
        }
        Q.recycle();
        return ecfVar;
    }

    public final jxe b0() {
        jxe sleVar;
        Parcel Q = Q(R(), 5);
        IBinder readStrongBinder = Q.readStrongBinder();
        int i = wre.b;
        if (readStrongBinder == null) {
            sleVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            sleVar = queryLocalInterface instanceof jxe ? (jxe) queryLocalInterface : new sle(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", (byte) 6);
        }
        Q.recycle();
        return sleVar;
    }
}
