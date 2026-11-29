// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pf0 extends c4 {
    public static final Parcelable.Creator<pf0> CREATOR = new q6e((byte) 1);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public of0 f;
    public of0 h;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a);
        m1f.l(parcel, 3, this.b);
        m1f.l(parcel, 4, this.c);
        m1f.l(parcel, 5, this.d);
        m1f.l(parcel, 6, this.e);
        m1f.k(parcel, 7, this.f, i);
        m1f.k(parcel, 8, this.h, i);
        m1f.s(parcel, r);
    }
}
