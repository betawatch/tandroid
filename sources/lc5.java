// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class lc5 {
    public final vy6 a;

    public lc5(vy6 vy6Var) {
        this.a = vy6Var;
    }

    public final cw5 a() {
        vy6 vy6Var = this.a;
        vy6Var.getClass();
        try {
            kth kthVar = (kth) vy6Var.a;
            Parcel Q = kthVar.Q(kthVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = qsf.a;
            LatLng createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            return new cw5(createFromParcel.a, createFromParcel.b);
        } catch (RemoteException e) {
            yaf.j(e);
            return null;
        }
    }

    public final void b(cw5 cw5Var) {
        LatLng latLng = new LatLng(cw5Var.a, cw5Var.b);
        vy6 vy6Var = this.a;
        vy6Var.getClass();
        try {
            kth kthVar = (kth) vy6Var.a;
            Parcel R = kthVar.R();
            qsf.b(R, latLng);
            kthVar.V(R, 3);
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }

    public final void c(float f) {
        vy6 vy6Var = this.a;
        vy6Var.getClass();
        try {
            kth kthVar = (kth) vy6Var.a;
            Parcel R = kthVar.R();
            R.writeFloat(f);
            kthVar.V(R, 22);
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }
}
