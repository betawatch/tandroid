// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class t15 {
    public final im6 a;

    public t15(im6 im6Var) {
        this.a = im6Var;
    }

    public final zk5 a() {
        im6 im6Var = this.a;
        im6Var.getClass();
        try {
            epf epfVar = (epf) im6Var.a;
            Parcel Q = epfVar.Q(epfVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = god.a;
            LatLng createFromParcel = Q.readInt() == 0 ? null : creator.createFromParcel(Q);
            Q.recycle();
            return new zk5(createFromParcel.a, createFromParcel.b);
        } catch (RemoteException e) {
            m6d.i(e);
            return null;
        }
    }

    public final void b(zk5 zk5Var) {
        LatLng latLng = new LatLng(zk5Var.a, zk5Var.b);
        im6 im6Var = this.a;
        im6Var.getClass();
        try {
            epf epfVar = (epf) im6Var.a;
            Parcel R = epfVar.R();
            god.b(R, latLng);
            epfVar.V(R, 3);
        } catch (RemoteException e) {
            m6d.i(e);
        }
    }

    public final void c(float f) {
        im6 im6Var = this.a;
        im6Var.getClass();
        try {
            epf epfVar = (epf) im6Var.a;
            Parcel R = epfVar.R();
            R.writeFloat(f);
            epfVar.V(R, 22);
        } catch (RemoteException e) {
            m6d.i(e);
        }
    }
}
