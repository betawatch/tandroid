// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class hk7 extends c4 {
    public static final Parcelable.Creator<hk7> CREATOR = new kcd(13);
    public final int a;
    public final int b;
    public final int c;
    public final long d;
    public final long e;
    public final String f;
    public final String h;
    public final int n;
    public final int r;

    public hk7(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i5) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = j2;
        this.f = str;
        this.h = str2;
        this.n = i4;
        this.r = i5;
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
        w4f.q(parcel, 4, 8);
        parcel.writeLong(this.d);
        w4f.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        w4f.l(parcel, 6, this.f);
        w4f.l(parcel, 7, this.h);
        w4f.q(parcel, 8, 4);
        parcel.writeInt(this.n);
        w4f.q(parcel, 9, 4);
        parcel.writeInt(this.r);
        w4f.s(parcel, r);
    }
}
