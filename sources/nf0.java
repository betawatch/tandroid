// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class nf0 extends c4 {
    public static final Parcelable.Creator<nf0> CREATOR = new z0e((byte) 16);
    public rf0 a;
    public String b;
    public String c;
    public sf0[] d;
    public pf0[] e;
    public String[] f;
    public kf0[] h;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.k(parcel, 2, this.a, i);
        v4f.l(parcel, 3, this.b);
        v4f.l(parcel, 4, this.c);
        v4f.o(parcel, 5, this.d, i);
        v4f.o(parcel, 6, this.e, i);
        v4f.m(parcel, 7, this.f);
        v4f.o(parcel, 8, this.h, i);
        v4f.s(parcel, r);
    }
}
