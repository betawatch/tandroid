// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ol6 extends c4 {
    public static final Parcelable.Creator<ol6> CREATOR = new zre((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        int i2 = this.a;
        x3f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        x3f.l(parcel, 3, this.b);
        double d = this.c;
        x3f.q(parcel, 4, 8);
        parcel.writeDouble(d);
        x3f.l(parcel, 5, this.d);
        long j = this.e;
        x3f.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        x3f.q(parcel, 7, 4);
        parcel.writeInt(i3);
        x3f.s(parcel, r);
    }
}
