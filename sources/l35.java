// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class l35 {
    public final io6 a;

    public l35(io6 io6Var) {
        this.a = io6Var;
    }

    public final an5 a() {
        io6 io6Var = this.a;
        io6Var.getClass();
        try {
            zrf zrfVar = (zrf) io6Var.a;
            Parcel Q = zrfVar.Q(zrfVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = crd.a;
            LatLng createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            return new an5(createFromParcel.a, createFromParcel.b);
        } catch (RemoteException e) {
            u5d.k(e);
            return null;
        }
    }

    public final void b(an5 an5Var) {
        LatLng latLng = new LatLng(an5Var.a, an5Var.b);
        io6 io6Var = this.a;
        io6Var.getClass();
        try {
            zrf zrfVar = (zrf) io6Var.a;
            Parcel R = zrfVar.R();
            crd.b(R, latLng);
            zrfVar.V(R, 3);
        } catch (RemoteException e) {
            u5d.k(e);
        }
    }

    public final void c(float f) {
        io6 io6Var = this.a;
        io6Var.getClass();
        try {
            zrf zrfVar = (zrf) io6Var.a;
            Parcel R = zrfVar.R();
            R.writeFloat(f);
            zrfVar.V(R, 22);
        } catch (RemoteException e) {
            u5d.k(e);
        }
    }
}
