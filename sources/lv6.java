// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lv6 extends c4 {
    public static final Parcelable.Creator<lv6> CREATOR = new wrg((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        int i2 = this.a;
        s4h.q(parcel, 2, 4);
        parcel.writeInt(i2);
        s4h.l(parcel, 3, this.b);
        double d = this.c;
        s4h.q(parcel, 4, 8);
        parcel.writeDouble(d);
        s4h.l(parcel, 5, this.d);
        long j = this.e;
        s4h.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        s4h.q(parcel, 7, 4);
        parcel.writeInt(i3);
        s4h.s(parcel, r);
    }
}
