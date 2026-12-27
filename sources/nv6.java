// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nv6 extends c4 {
    public static final Parcelable.Creator<nv6> CREATOR = new ltg((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        int i2 = this.a;
        g6h.q(parcel, 2, 4);
        parcel.writeInt(i2);
        g6h.l(parcel, 3, this.b);
        double d = this.c;
        g6h.q(parcel, 4, 8);
        parcel.writeDouble(d);
        g6h.l(parcel, 5, this.d);
        long j = this.e;
        g6h.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        g6h.q(parcel, 7, 4);
        parcel.writeInt(i3);
        g6h.s(parcel, r);
    }
}
