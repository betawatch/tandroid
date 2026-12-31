// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ksi extends e4 {
    public static final Parcelable.Creator<ksi> CREATOR = new kdi(27);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public ksi(int i, int i2, int i3, long j, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        o8i.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        o8i.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        o8i.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        o8i.s(parcel, r);
    }
}
