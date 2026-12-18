// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class kg0 extends c4 {
    public static final Parcelable.Creator<kg0> CREATOR = new rfe((byte) 16);
    public og0 a;
    public String b;
    public String c;
    public pg0[] d;
    public mg0[] e;
    public String[] f;
    public hg0[] h;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.k(parcel, 2, this.a, i);
        hkf.l(parcel, 3, this.b);
        hkf.l(parcel, 4, this.c);
        hkf.o(parcel, 5, this.d, i);
        hkf.o(parcel, 6, this.e, i);
        hkf.m(parcel, 7, this.f);
        hkf.o(parcel, 8, this.h, i);
        hkf.s(parcel, r);
    }
}
