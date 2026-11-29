// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class hk6 extends c4 {
    public static final Parcelable.Creator<hk6> CREATOR = new rpe((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        int i2 = this.a;
        m1f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        m1f.l(parcel, 3, this.b);
        double d = this.c;
        m1f.q(parcel, 4, 8);
        parcel.writeDouble(d);
        m1f.l(parcel, 5, this.d);
        long j = this.e;
        m1f.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        m1f.q(parcel, 7, 4);
        parcel.writeInt(i3);
        m1f.s(parcel, r);
    }
}
