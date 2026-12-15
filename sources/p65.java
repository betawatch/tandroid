// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class p65 {
    public final tr6 a;

    public p65(tr6 tr6Var) {
        this.a = tr6Var;
    }

    public final hq5 a() {
        tr6 tr6Var = this.a;
        tr6Var.getClass();
        try {
            xwf xwfVar = (xwf) tr6Var.a;
            Parcel Q = xwfVar.Q(xwfVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = zvd.a;
            LatLng createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            return new hq5(createFromParcel.a, createFromParcel.b);
        } catch (RemoteException e) {
            oad.g(e);
            return null;
        }
    }

    public final void b(hq5 hq5Var) {
        LatLng latLng = new LatLng(hq5Var.a, hq5Var.b);
        tr6 tr6Var = this.a;
        tr6Var.getClass();
        try {
            xwf xwfVar = (xwf) tr6Var.a;
            Parcel R = xwfVar.R();
            zvd.b(R, latLng);
            xwfVar.V(R, 3);
        } catch (RemoteException e) {
            oad.g(e);
        }
    }

    public final void c(float f) {
        tr6 tr6Var = this.a;
        tr6Var.getClass();
        try {
            xwf xwfVar = (xwf) tr6Var.a;
            Parcel R = xwfVar.R();
            R.writeFloat(f);
            xwfVar.V(R, 22);
        } catch (RemoteException e) {
            oad.g(e);
        }
    }
}
