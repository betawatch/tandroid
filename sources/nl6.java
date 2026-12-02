// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class nl6 extends c4 {
    public static final Parcelable.Creator<nl6> CREATOR = new ase((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        int i2 = this.a;
        y3f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        y3f.l(parcel, 3, this.b);
        double d = this.c;
        y3f.q(parcel, 4, 8);
        parcel.writeDouble(d);
        y3f.l(parcel, 5, this.d);
        long j = this.e;
        y3f.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        y3f.q(parcel, 7, 4);
        parcel.writeInt(i3);
        y3f.s(parcel, r);
    }
}
