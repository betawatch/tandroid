// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class of6 extends c4 implements ch9 {
    public static final Parcelable.Creator<of6> CREATOR = new vcd((byte) 3);
    public final Status a;
    public final pf6 b;

    public of6(Status status, pf6 pf6Var) {
        this.a = status;
        this.b = pf6Var;
    }

    @Override // ch9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.k(parcel, 1, this.a, i);
        m1f.k(parcel, 2, this.b, i);
        m1f.s(parcel, r);
    }
}
