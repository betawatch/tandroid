// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class lf0 extends c4 {
    public static final Parcelable.Creator<lf0> CREATOR = new srd(20);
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
        int r = w4f.r(parcel, 20293);
        int i2 = this.a;
        w4f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        w4f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        w4f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        int i5 = this.d;
        w4f.q(parcel, 5, 4);
        parcel.writeInt(i5);
        int i6 = this.e;
        w4f.q(parcel, 6, 4);
        parcel.writeInt(i6);
        int i7 = this.f;
        w4f.q(parcel, 7, 4);
        parcel.writeInt(i7);
        boolean z = this.h;
        w4f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        w4f.l(parcel, 9, this.n);
        w4f.s(parcel, r);
    }
}
