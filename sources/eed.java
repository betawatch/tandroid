// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class eed extends c4 {
    public static final Parcelable.Creator<eed> CREATOR = new jcd((byte) 11);
    public final int a;
    public final red b;

    public eed(int i, red redVar) {
        this.a = i;
        this.b = redVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        v4f.k(parcel, 2, this.b, i);
        v4f.s(parcel, r);
    }
}
