// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class mv6 extends c4 {
    public static final Parcelable.Creator<mv6> CREATOR = new ltg((byte) 10);
    public String a;
    public nv6 b;
    public ovd c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a);
        g6h.k(parcel, 3, this.b, i);
        g6h.k(parcel, 5, this.c, i);
        g6h.s(parcel, r);
    }
}
