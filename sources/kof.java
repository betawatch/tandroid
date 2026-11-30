// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class kof extends c4 {
    public static final Parcelable.Creator<kof> CREATOR = new i9f(27);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public kof(int i, int i2, int i3, long j, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        u2f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        u2f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        u2f.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        u2f.s(parcel, r);
    }
}
