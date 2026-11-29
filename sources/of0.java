// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class of0 extends c4 {
    public static final Parcelable.Creator<of0> CREATOR = new iod(20);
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
        int r = m1f.r(parcel, 20293);
        int i2 = this.a;
        m1f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        m1f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        m1f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        int i5 = this.d;
        m1f.q(parcel, 5, 4);
        parcel.writeInt(i5);
        int i6 = this.e;
        m1f.q(parcel, 6, 4);
        parcel.writeInt(i6);
        int i7 = this.f;
        m1f.q(parcel, 7, 4);
        parcel.writeInt(i7);
        boolean z = this.h;
        m1f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        m1f.l(parcel, 9, this.n);
        m1f.s(parcel, r);
    }
}
