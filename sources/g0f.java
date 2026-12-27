// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class g0f extends c4 {
    public static final Parcelable.Creator<g0f> CREATOR = new vbh((byte) 9);
    public String a;
    public String b;
    public ovd c;
    public ffe d;
    public ffe e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a);
        g6h.l(parcel, 3, this.b);
        g6h.k(parcel, 4, this.c, i);
        g6h.k(parcel, 5, this.d, i);
        g6h.k(parcel, 6, this.e, i);
        g6h.s(parcel, r);
    }
}
