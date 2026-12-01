// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class npf extends c4 {
    public static final Parcelable.Creator<npf> CREATOR = new laf(27);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public npf(int i, int i2, int i3, long j, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        y3f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        y3f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        y3f.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        y3f.s(parcel, r);
    }
}
