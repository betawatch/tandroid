// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class h45 {
    public final dp6 a;

    public h45(dp6 dp6Var) {
        this.a = dp6Var;
    }

    public final wn5 a() {
        dp6 dp6Var = this.a;
        dp6Var.getClass();
        try {
            ysf ysfVar = (ysf) dp6Var.a;
            Parcel Q = ysfVar.Q(ysfVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = bsd.a;
            LatLng createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            return new wn5(createFromParcel.a, createFromParcel.b);
        } catch (RemoteException e) {
            h7d.k(e);
            return null;
        }
    }

    public final void b(wn5 wn5Var) {
        LatLng latLng = new LatLng(wn5Var.a, wn5Var.b);
        dp6 dp6Var = this.a;
        dp6Var.getClass();
        try {
            ysf ysfVar = (ysf) dp6Var.a;
            Parcel R = ysfVar.R();
            bsd.b(R, latLng);
            ysfVar.V(R, 3);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void c(float f) {
        dp6 dp6Var = this.a;
        dp6Var.getClass();
        try {
            ysf ysfVar = (ysf) dp6Var.a;
            Parcel R = ysfVar.R();
            R.writeFloat(f);
            ysfVar.V(R, 22);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }
}
