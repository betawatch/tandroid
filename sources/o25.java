// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class o25 {
    public final ln6 a;

    public o25(ln6 ln6Var) {
        this.a = ln6Var;
    }

    public final dm5 a() {
        ln6 ln6Var = this.a;
        ln6Var.getClass();
        try {
            wqf wqfVar = (wqf) ln6Var.a;
            Parcel Q = wqfVar.Q(wqfVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = ypd.a;
            LatLng createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            return new dm5(createFromParcel.a, createFromParcel.b);
        } catch (RemoteException e) {
            p4d.k(e);
            return null;
        }
    }

    public final void b(dm5 dm5Var) {
        LatLng latLng = new LatLng(dm5Var.a, dm5Var.b);
        ln6 ln6Var = this.a;
        ln6Var.getClass();
        try {
            wqf wqfVar = (wqf) ln6Var.a;
            Parcel R = wqfVar.R();
            ypd.b(R, latLng);
            wqfVar.V(R, 3);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    public final void c(float f) {
        ln6 ln6Var = this.a;
        ln6Var.getClass();
        try {
            wqf wqfVar = (wqf) ln6Var.a;
            Parcel R = wqfVar.R();
            R.writeFloat(f);
            wqfVar.V(R, 22);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }
}
