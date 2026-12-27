// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kc5 {
    public final hy6 a;

    public kc5(hy6 hy6Var) {
        this.a = hy6Var;
    }

    public final aw5 a() {
        hy6 hy6Var = this.a;
        hy6Var.getClass();
        try {
            vrh vrhVar = (vrh) hy6Var.a;
            Parcel Q = vrhVar.Q(vrhVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = brf.a;
            LatLng createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            return new aw5(createFromParcel.a, createFromParcel.b);
        } catch (RemoteException e) {
            j9f.j(e);
            return null;
        }
    }

    public final void b(aw5 aw5Var) {
        LatLng latLng = new LatLng(aw5Var.a, aw5Var.b);
        hy6 hy6Var = this.a;
        hy6Var.getClass();
        try {
            vrh vrhVar = (vrh) hy6Var.a;
            Parcel R = vrhVar.R();
            brf.b(R, latLng);
            vrhVar.V(R, 3);
        } catch (RemoteException e) {
            j9f.j(e);
        }
    }

    public final void c(float f) {
        hy6 hy6Var = this.a;
        hy6Var.getClass();
        try {
            vrh vrhVar = (vrh) hy6Var.a;
            Parcel R = vrhVar.R();
            R.writeFloat(f);
            vrhVar.V(R, 22);
        } catch (RemoteException e) {
            j9f.j(e);
        }
    }
}
