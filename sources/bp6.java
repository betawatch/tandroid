// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class bp6 extends c4 {
    public static final Parcelable.Creator<bp6> CREATOR = new hxe((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        int i2 = this.a;
        m9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        m9f.l(parcel, 3, this.b);
        double d = this.c;
        m9f.q(parcel, 4, 8);
        parcel.writeDouble(d);
        m9f.l(parcel, 5, this.d);
        long j = this.e;
        m9f.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        m9f.q(parcel, 7, 4);
        parcel.writeInt(i3);
        m9f.s(parcel, r);
    }
}
