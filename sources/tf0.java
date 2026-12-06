// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tf0 extends c4 {
    public static final Parcelable.Creator<tf0> CREATOR = new u2e((byte) 16);
    public xf0 a;
    public String b;
    public String c;
    public yf0[] d;
    public vf0[] e;
    public String[] f;
    public qf0[] h;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.k(parcel, 2, this.a, i);
        u6f.l(parcel, 3, this.b);
        u6f.l(parcel, 4, this.c);
        u6f.o(parcel, 5, this.d, i);
        u6f.o(parcel, 6, this.e, i);
        u6f.m(parcel, 7, this.f);
        u6f.o(parcel, 8, this.h, i);
        u6f.s(parcel, r);
    }
}
