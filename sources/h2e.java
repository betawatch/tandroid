// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class h2e extends c4 {
    public static final Parcelable.Creator<h2e> CREATOR = new z0e((byte) 3);
    public final int a;
    public final zjd b;

    public h2e(int i, zjd zjdVar) {
        this.a = i;
        this.b = zjdVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        v4f.k(parcel, 3, this.b, i);
        v4f.s(parcel, r);
    }
}
