// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class oe0 extends c4 {
    public static final Parcelable.Creator<oe0> CREATOR = new opd(20);
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean h;
    public String n;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        int i2 = this.a;
        u2f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        u2f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        u2f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        int i5 = this.d;
        u2f.q(parcel, 5, 4);
        parcel.writeInt(i5);
        int i6 = this.e;
        u2f.q(parcel, 6, 4);
        parcel.writeInt(i6);
        int i7 = this.f;
        u2f.q(parcel, 7, 4);
        parcel.writeInt(i7);
        boolean z = this.h;
        u2f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        u2f.l(parcel, 9, this.n);
        u2f.s(parcel, r);
    }
}
