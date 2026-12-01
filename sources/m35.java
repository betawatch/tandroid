// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class m35 {
    public final jo6 a;

    public m35(jo6 jo6Var) {
        this.a = jo6Var;
    }

    public final bn5 a() {
        jo6 jo6Var = this.a;
        jo6Var.getClass();
        try {
            yrf yrfVar = (yrf) jo6Var.a;
            Parcel Q = yrfVar.Q(yrfVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = brd.a;
            LatLng createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            return new bn5(createFromParcel.a, createFromParcel.b);
        } catch (RemoteException e) {
            s5d.k(e);
            return null;
        }
    }

    public final void b(bn5 bn5Var) {
        LatLng latLng = new LatLng(bn5Var.a, bn5Var.b);
        jo6 jo6Var = this.a;
        jo6Var.getClass();
        try {
            yrf yrfVar = (yrf) jo6Var.a;
            Parcel R = yrfVar.R();
            brd.b(R, latLng);
            yrfVar.V(R, 3);
        } catch (RemoteException e) {
            s5d.k(e);
        }
    }

    public final void c(float f) {
        jo6 jo6Var = this.a;
        jo6Var.getClass();
        try {
            yrf yrfVar = (yrf) jo6Var.a;
            Parcel R = yrfVar.R();
            R.writeFloat(f);
            yrfVar.V(R, 22);
        } catch (RemoteException e) {
            s5d.k(e);
        }
    }
}
