// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qk6 extends c4 {
    public static final Parcelable.Creator<qk6> CREATOR = new xqe((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        int i2 = this.a;
        u2f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        u2f.l(parcel, 3, this.b);
        double d = this.c;
        u2f.q(parcel, 4, 8);
        parcel.writeDouble(d);
        u2f.l(parcel, 5, this.d);
        long j = this.e;
        u2f.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        u2f.q(parcel, 7, 4);
        parcel.writeInt(i3);
        u2f.s(parcel, r);
    }
}
