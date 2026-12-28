// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class i85 {
    public final xr6 a;

    public i85(xr6 xr6Var) {
        this.a = xr6Var;
    }

    public final nq5 a() {
        xr6 xr6Var = this.a;
        xr6Var.getClass();
        try {
            rji rjiVar = (rji) xr6Var.a;
            Parcel Q = rjiVar.Q(rjiVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = yig.a;
            LatLng createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            return new nq5(createFromParcel.a, createFromParcel.b);
        } catch (RemoteException e) {
            i1g.i(e);
            return null;
        }
    }

    public final void b(nq5 nq5Var) {
        LatLng latLng = new LatLng(nq5Var.a, nq5Var.b);
        xr6 xr6Var = this.a;
        xr6Var.getClass();
        try {
            rji rjiVar = (rji) xr6Var.a;
            Parcel R = rjiVar.R();
            yig.b(R, latLng);
            rjiVar.V(R, 3);
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }

    public final void c(float f) {
        xr6 xr6Var = this.a;
        xr6Var.getClass();
        try {
            rji rjiVar = (rji) xr6Var.a;
            Parcel R = rjiVar.R();
            R.writeFloat(f);
            rjiVar.V(R, 22);
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }
}
