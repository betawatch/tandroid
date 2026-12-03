// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class lf0 extends c4 {
    public static final Parcelable.Creator<lf0> CREATOR = new rrd(20);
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
        int r = v4f.r(parcel, 20293);
        int i2 = this.a;
        v4f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        v4f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        v4f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        int i5 = this.d;
        v4f.q(parcel, 5, 4);
        parcel.writeInt(i5);
        int i6 = this.e;
        v4f.q(parcel, 6, 4);
        parcel.writeInt(i6);
        int i7 = this.f;
        v4f.q(parcel, 7, 4);
        parcel.writeInt(i7);
        boolean z = this.h;
        v4f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        v4f.l(parcel, 9, this.n);
        v4f.s(parcel, r);
    }
}
