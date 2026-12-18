// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qp6 extends c4 implements eu9 {
    public static final Parcelable.Creator<qp6> CREATOR = new evd((byte) 3);
    public final Status a;
    public final rp6 b;

    public qp6(Status status, rp6 rp6Var) {
        this.a = status;
        this.b = rp6Var;
    }

    @Override // eu9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.k(parcel, 1, this.a, i);
        hkf.k(parcel, 2, this.b, i);
        hkf.s(parcel, r);
    }
}
