// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class nqf extends c4 {
    public static final Parcelable.Creator<nqf> CREATOR = new lbf(27);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public nqf(int i, int i2, int i3, long j, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        w4f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        w4f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        w4f.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        w4f.s(parcel, r);
    }
}
