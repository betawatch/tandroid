// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class j85 {
    public final et6 a;

    public j85(et6 et6Var) {
        this.a = et6Var;
    }

    public final pq5 a() {
        et6 et6Var = this.a;
        et6Var.getClass();
        try {
            lni lniVar = (lni) et6Var.a;
            Parcel Q = lniVar.Q(lniVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = smg.a;
            LatLng createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            return new pq5(createFromParcel.a, createFromParcel.b);
        } catch (RemoteException e) {
            i3g.k(e);
            return null;
        }
    }

    public final void b(pq5 pq5Var) {
        LatLng latLng = new LatLng(pq5Var.a, pq5Var.b);
        et6 et6Var = this.a;
        et6Var.getClass();
        try {
            lni lniVar = (lni) et6Var.a;
            Parcel R = lniVar.R();
            smg.b(R, latLng);
            lniVar.V(R, 3);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    public final void c(float f) {
        et6 et6Var = this.a;
        et6Var.getClass();
        try {
            lni lniVar = (lni) et6Var.a;
            Parcel R = lniVar.R();
            R.writeFloat(f);
            lniVar.V(R, 22);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }
}
