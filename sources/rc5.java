// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class rc5 {
    public final cz6 a;

    public rc5(cz6 cz6Var) {
        this.a = cz6Var;
    }

    public final lw5 a() {
        cz6 cz6Var = this.a;
        cz6Var.getClass();
        try {
            dag dagVar = (dag) cz6Var.a;
            Parcel Q = dagVar.Q(dagVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = j9e.a;
            LatLng createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            return new lw5(createFromParcel.a, createFromParcel.b);
        } catch (RemoteException e) {
            uod.k(e);
            return null;
        }
    }

    public final void b(lw5 lw5Var) {
        LatLng latLng = new LatLng(lw5Var.a, lw5Var.b);
        cz6 cz6Var = this.a;
        cz6Var.getClass();
        try {
            dag dagVar = (dag) cz6Var.a;
            Parcel R = dagVar.R();
            j9e.b(R, latLng);
            dagVar.V(R, 3);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    public final void c(float f) {
        cz6 cz6Var = this.a;
        cz6Var.getClass();
        try {
            dag dagVar = (dag) cz6Var.a;
            Parcel R = dagVar.R();
            R.writeFloat(f);
            dagVar.V(R, 22);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }
}
