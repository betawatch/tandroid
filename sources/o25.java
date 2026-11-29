// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class o25 {
    public final cn6 a;

    public o25(cn6 cn6Var) {
        this.a = cn6Var;
    }

    public final ul5 a() {
        cn6 cn6Var = this.a;
        cn6Var.getClass();
        try {
            qpf qpfVar = (qpf) cn6Var.a;
            Parcel Q = qpfVar.Q(qpfVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = sod.a;
            LatLng createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            return new ul5(createFromParcel.a, createFromParcel.b);
        } catch (RemoteException e) {
            w3d.k(e);
            return null;
        }
    }

    public final void b(ul5 ul5Var) {
        LatLng latLng = new LatLng(ul5Var.a, ul5Var.b);
        cn6 cn6Var = this.a;
        cn6Var.getClass();
        try {
            qpf qpfVar = (qpf) cn6Var.a;
            Parcel R = qpfVar.R();
            sod.b(R, latLng);
            qpfVar.V(R, 3);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    public final void c(float f) {
        cn6 cn6Var = this.a;
        cn6Var.getClass();
        try {
            qpf qpfVar = (qpf) cn6Var.a;
            Parcel R = qpfVar.R();
            R.writeFloat(f);
            qpfVar.V(R, 22);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }
}
