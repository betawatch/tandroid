// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ep6 extends c4 {
    public static final Parcelable.Creator<ep6> CREATOR = new lxe((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        int i2 = this.a;
        q9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        q9f.l(parcel, 3, this.b);
        double d = this.c;
        q9f.q(parcel, 4, 8);
        parcel.writeDouble(d);
        q9f.l(parcel, 5, this.d);
        long j = this.e;
        q9f.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        q9f.q(parcel, 7, 4);
        parcel.writeInt(i3);
        q9f.s(parcel, r);
    }
}
