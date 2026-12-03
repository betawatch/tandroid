// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ph6 extends c4 implements sj9 {
    public static final Parcelable.Creator<ph6> CREATOR = new dgd((byte) 3);
    public final Status a;
    public final qh6 b;

    public ph6(Status status, qh6 qh6Var) {
        this.a = status;
        this.b = qh6Var;
    }

    @Override // sj9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.k(parcel, 1, this.a, i);
        v4f.k(parcel, 2, this.b, i);
        v4f.s(parcel, r);
    }
}
