// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class g45 {
    public final cp6 a;

    public g45(cp6 cp6Var) {
        this.a = cp6Var;
    }

    public final vn5 a() {
        cp6 cp6Var = this.a;
        cp6Var.getClass();
        try {
            zsf zsfVar = (zsf) cp6Var.a;
            Parcel Q = zsfVar.Q(zsfVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = csd.a;
            LatLng createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            return new vn5(createFromParcel.a, createFromParcel.b);
        } catch (RemoteException e) {
            h7d.k(e);
            return null;
        }
    }

    public final void b(vn5 vn5Var) {
        LatLng latLng = new LatLng(vn5Var.a, vn5Var.b);
        cp6 cp6Var = this.a;
        cp6Var.getClass();
        try {
            zsf zsfVar = (zsf) cp6Var.a;
            Parcel R = zsfVar.R();
            csd.b(R, latLng);
            zsfVar.V(R, 3);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void c(float f) {
        cp6 cp6Var = this.a;
        cp6Var.getClass();
        try {
            zsf zsfVar = (zsf) cp6Var.a;
            Parcel R = zsfVar.R();
            R.writeFloat(f);
            zsfVar.V(R, 22);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }
}
