// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hh0 extends c4 {
    public static final Parcelable.Creator<hh0> CREATOR = new mag((byte) 1);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public gh0 f;
    public gh0 h;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a);
        g6h.l(parcel, 3, this.b);
        g6h.l(parcel, 4, this.c);
        g6h.l(parcel, 5, this.d);
        g6h.l(parcel, 6, this.e);
        g6h.k(parcel, 7, this.f, i);
        g6h.k(parcel, 8, this.h, i);
        g6h.s(parcel, r);
    }
}
