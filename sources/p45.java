// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class p45 {
    public final np6 a;

    public p45(np6 np6Var) {
        this.a = np6Var;
    }

    public final do5 a() {
        np6 np6Var = this.a;
        np6Var.getClass();
        try {
            ouf oufVar = (ouf) np6Var.a;
            Parcel Q = oufVar.Q(oufVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = rtd.a;
            LatLng createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            return new do5(createFromParcel.a, createFromParcel.b);
        } catch (RemoteException e) {
            b8d.j(e);
            return null;
        }
    }

    public final void b(do5 do5Var) {
        LatLng latLng = new LatLng(do5Var.a, do5Var.b);
        np6 np6Var = this.a;
        np6Var.getClass();
        try {
            ouf oufVar = (ouf) np6Var.a;
            Parcel R = oufVar.R();
            rtd.b(R, latLng);
            oufVar.V(R, 3);
        } catch (RemoteException e) {
            b8d.j(e);
        }
    }

    public final void c(float f) {
        np6 np6Var = this.a;
        np6Var.getClass();
        try {
            ouf oufVar = (ouf) np6Var.a;
            Parcel R = oufVar.R();
            R.writeFloat(f);
            oufVar.V(R, 22);
        } catch (RemoteException e) {
            b8d.j(e);
        }
    }
}
