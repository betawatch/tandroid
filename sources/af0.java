// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class af0 extends c4 {
    public static final Parcelable.Creator<af0> CREATOR = new a0e((byte) 16);
    public ef0 a;
    public String b;
    public String c;
    public ff0[] d;
    public cf0[] e;
    public String[] f;
    public xe0[] h;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.k(parcel, 2, this.a, i);
        y3f.l(parcel, 3, this.b);
        y3f.l(parcel, 4, this.c);
        y3f.o(parcel, 5, this.d, i);
        y3f.o(parcel, 6, this.e, i);
        y3f.m(parcel, 7, this.f);
        y3f.o(parcel, 8, this.h, i);
        y3f.s(parcel, r);
    }
}
