// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class cp6 extends c4 {
    public static final Parcelable.Creator<cp6> CREATOR = new jxe((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        int i2 = this.a;
        o9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        o9f.l(parcel, 3, this.b);
        double d = this.c;
        o9f.q(parcel, 4, 8);
        parcel.writeDouble(d);
        o9f.l(parcel, 5, this.d);
        long j = this.e;
        o9f.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        o9f.q(parcel, 7, 4);
        parcel.writeInt(i3);
        o9f.s(parcel, r);
    }
}
