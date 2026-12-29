// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class og0 extends c4 {
    public static final Parcelable.Creator<og0> CREATOR = new o4h((byte) 1);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public ng0 f;
    public ng0 h;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.l(parcel, 3, this.b);
        n0i.l(parcel, 4, this.c);
        n0i.l(parcel, 5, this.d);
        n0i.l(parcel, 6, this.e);
        n0i.k(parcel, 7, this.f, i);
        n0i.k(parcel, 8, this.h, i);
        n0i.s(parcel, r);
    }
}
