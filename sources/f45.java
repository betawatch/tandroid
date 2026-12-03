// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class f45 {
    public final bp6 a;

    public f45(bp6 bp6Var) {
        this.a = bp6Var;
    }

    public final un5 a() {
        bp6 bp6Var = this.a;
        bp6Var.getClass();
        try {
            ysf ysfVar = (ysf) bp6Var.a;
            Parcel Q = ysfVar.Q(ysfVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = bsd.a;
            LatLng createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            return new un5(createFromParcel.a, createFromParcel.b);
        } catch (RemoteException e) {
            g7d.k(e);
            return null;
        }
    }

    public final void b(un5 un5Var) {
        LatLng latLng = new LatLng(un5Var.a, un5Var.b);
        bp6 bp6Var = this.a;
        bp6Var.getClass();
        try {
            ysf ysfVar = (ysf) bp6Var.a;
            Parcel R = ysfVar.R();
            bsd.b(R, latLng);
            ysfVar.V(R, 3);
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }

    public final void c(float f) {
        bp6 bp6Var = this.a;
        bp6Var.getClass();
        try {
            ysf ysfVar = (ysf) bp6Var.a;
            Parcel R = ysfVar.R();
            R.writeFloat(f);
            ysfVar.V(R, 22);
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }
}
