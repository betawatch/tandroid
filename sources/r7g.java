// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class r7g extends c4 {
    public static final Parcelable.Creator<r7g> CREATOR = new psf(27);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public r7g(int i, int i2, int i3, long j, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        umf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        umf.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        umf.s(parcel, r);
    }
}
