// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class im6 extends c4 {
    public static final Parcelable.Creator<im6> CREATOR = new zse((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        int i2 = this.a;
        w4f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        w4f.l(parcel, 3, this.b);
        double d = this.c;
        w4f.q(parcel, 4, 8);
        parcel.writeDouble(d);
        w4f.l(parcel, 5, this.d);
        long j = this.e;
        w4f.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        w4f.q(parcel, 7, 4);
        parcel.writeInt(i3);
        w4f.s(parcel, r);
    }
}
