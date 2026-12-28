// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ng0 extends c4 {
    public static final Parcelable.Creator<ng0> CREATOR = new oig(20);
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
        int r = wwh.r(parcel, 20293);
        int i2 = this.a;
        wwh.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        wwh.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        wwh.q(parcel, 4, 4);
        parcel.writeInt(i4);
        int i5 = this.d;
        wwh.q(parcel, 5, 4);
        parcel.writeInt(i5);
        int i6 = this.e;
        wwh.q(parcel, 6, 4);
        parcel.writeInt(i6);
        int i7 = this.f;
        wwh.q(parcel, 7, 4);
        parcel.writeInt(i7);
        boolean z = this.h;
        wwh.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        wwh.l(parcel, 9, this.n);
        wwh.s(parcel, r);
    }
}
