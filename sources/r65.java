// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class r65 {
    public final vr6 a;

    public r65(vr6 vr6Var) {
        this.a = vr6Var;
    }

    public final jq5 a() {
        vr6 vr6Var = this.a;
        vr6Var.getClass();
        try {
            hxf hxfVar = (hxf) vr6Var.a;
            Parcel Q = hxfVar.Q(hxfVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = jwd.a;
            LatLng createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            return new jq5(createFromParcel.a, createFromParcel.b);
        } catch (RemoteException e) {
            xad.g(e);
            return null;
        }
    }

    public final void b(jq5 jq5Var) {
        LatLng latLng = new LatLng(jq5Var.a, jq5Var.b);
        vr6 vr6Var = this.a;
        vr6Var.getClass();
        try {
            hxf hxfVar = (hxf) vr6Var.a;
            Parcel R = hxfVar.R();
            jwd.b(R, latLng);
            hxfVar.V(R, 3);
        } catch (RemoteException e) {
            xad.g(e);
        }
    }

    public final void c(float f) {
        vr6 vr6Var = this.a;
        vr6Var.getClass();
        try {
            hxf hxfVar = (hxf) vr6Var.a;
            Parcel R = hxfVar.R();
            R.writeFloat(f);
            hxfVar.V(R, 22);
        } catch (RemoteException e) {
            xad.g(e);
        }
    }
}
