// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class hyf extends c4 {
    public static final Parcelable.Creator<hyf> CREATOR = new ejf(27);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public hyf(int i, int i2, int i3, long j, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        ucf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        ucf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        ucf.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        ucf.s(parcel, r);
    }
}
