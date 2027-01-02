// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class s35 {
    public final dn6 a;

    public s35(dn6 dn6Var) {
        this.a = dn6Var;
    }

    public final ll5 a() {
        dn6 dn6Var = this.a;
        dn6Var.getClass();
        try {
            pui puiVar = (pui) dn6Var.a;
            Parcel Q = puiVar.Q(puiVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = aug.a;
            LatLng createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            return new ll5(createFromParcel.a, createFromParcel.b);
        } catch (RemoteException e) {
            tag.k(e);
            return null;
        }
    }

    public final void b(ll5 ll5Var) {
        LatLng latLng = new LatLng(ll5Var.a, ll5Var.b);
        dn6 dn6Var = this.a;
        dn6Var.getClass();
        try {
            pui puiVar = (pui) dn6Var.a;
            Parcel R = puiVar.R();
            aug.b(R, latLng);
            puiVar.V(R, 3);
        } catch (RemoteException e) {
            tag.k(e);
        }
    }

    public final void c(float f) {
        dn6 dn6Var = this.a;
        dn6Var.getClass();
        try {
            pui puiVar = (pui) dn6Var.a;
            Parcel R = puiVar.R();
            R.writeFloat(f);
            puiVar.V(R, 22);
        } catch (RemoteException e) {
            tag.k(e);
        }
    }
}
