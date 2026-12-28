// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class fp6 extends c4 {
    public static final Parcelable.Creator<fp6> CREATOR = new sjh((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        int i2 = this.a;
        wwh.q(parcel, 2, 4);
        parcel.writeInt(i2);
        wwh.l(parcel, 3, this.b);
        double d = this.c;
        wwh.q(parcel, 4, 8);
        parcel.writeDouble(d);
        wwh.l(parcel, 5, this.d);
        long j = this.e;
        wwh.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        wwh.q(parcel, 7, 4);
        parcel.writeInt(i3);
        wwh.s(parcel, r);
    }
}
