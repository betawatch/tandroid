// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class pe0 extends c4 {
    public static final Parcelable.Creator<pe0> CREATOR = new w7e((byte) 1);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public oe0 f;
    public oe0 h;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.l(parcel, 3, this.b);
        u2f.l(parcel, 4, this.c);
        u2f.l(parcel, 5, this.d);
        u2f.l(parcel, 6, this.e);
        u2f.k(parcel, 7, this.f, i);
        u2f.k(parcel, 8, this.h, i);
        u2f.s(parcel, r);
    }
}
