// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qe0 extends c4 {
    public static final Parcelable.Creator<qe0> CREATOR = new xyd((byte) 16);
    public ue0 a;
    public String b;
    public String c;
    public ve0[] d;
    public se0[] e;
    public String[] f;
    public ne0[] h;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.k(parcel, 2, this.a, i);
        u2f.l(parcel, 3, this.b);
        u2f.l(parcel, 4, this.c);
        u2f.o(parcel, 5, this.d, i);
        u2f.o(parcel, 6, this.e, i);
        u2f.m(parcel, 7, this.f);
        u2f.o(parcel, 8, this.h, i);
        u2f.s(parcel, r);
    }
}
