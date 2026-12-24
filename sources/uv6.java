// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class uv6 extends c4 {
    public static final Parcelable.Creator<uv6> CREATOR = new faf((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        int i2 = this.a;
        umf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        umf.l(parcel, 3, this.b);
        double d = this.c;
        umf.q(parcel, 4, 8);
        parcel.writeDouble(d);
        umf.l(parcel, 5, this.d);
        long j = this.e;
        umf.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        umf.q(parcel, 7, 4);
        parcel.writeInt(i3);
        umf.s(parcel, r);
    }
}
