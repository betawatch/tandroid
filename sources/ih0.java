// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ih0 extends c4 {
    public static final Parcelable.Creator<ih0> CREATOR = new n1g((byte) 16);
    public mh0 a;
    public String b;
    public String c;
    public nh0[] d;
    public kh0[] e;
    public String[] f;
    public fh0[] h;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.k(parcel, 2, this.a, i);
        g6h.l(parcel, 3, this.b);
        g6h.l(parcel, 4, this.c);
        g6h.o(parcel, 5, this.d, i);
        g6h.o(parcel, 6, this.e, i);
        g6h.m(parcel, 7, this.f);
        g6h.o(parcel, 8, this.h, i);
        g6h.s(parcel, r);
    }
}
