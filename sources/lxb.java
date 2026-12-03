// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class lxb extends c4 {
    public static final Parcelable.Creator<lxb> CREATOR = new yse(23);
    public long a;
    public long b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        long j = this.a;
        v4f.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        v4f.q(parcel, 3, 8);
        parcel.writeLong(j2);
        v4f.s(parcel, r);
    }
}
