// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class mpf extends c4 {
    public static final Parcelable.Creator<mpf> CREATOR = new kaf(27);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public mpf(int i, int i2, int i3, long j, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        x3f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        x3f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        x3f.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        x3f.s(parcel, r);
    }
}
