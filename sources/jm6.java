// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class jm6 extends e4 {
    public static final Parcelable.Creator<jm6> CREATOR = new avh((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        int i2 = this.a;
        o8i.q(parcel, 2, 4);
        parcel.writeInt(i2);
        o8i.l(parcel, 3, this.b);
        double d = this.c;
        o8i.q(parcel, 4, 8);
        parcel.writeDouble(d);
        o8i.l(parcel, 5, this.d);
        long j = this.e;
        o8i.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        o8i.q(parcel, 7, 4);
        parcel.writeInt(i3);
        o8i.s(parcel, r);
    }
}
