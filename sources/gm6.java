// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class gm6 extends c4 {
    public static final Parcelable.Creator<gm6> CREATOR = new yse((byte) 10);
    public String a;
    public hm6 b;
    public lxb c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a);
        v4f.k(parcel, 3, this.b, i);
        v4f.k(parcel, 5, this.c, i);
        v4f.s(parcel, r);
    }
}
