// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class nsf extends c4 {
    public static final Parcelable.Creator<nsf> CREATOR = new pvf((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static nsf b(lp3 lp3Var) {
        nsf nsfVar = new nsf();
        ae0 ae0Var = (ae0) lp3Var.b;
        nsfVar.a = ae0Var.a;
        nsfVar.b = ae0Var.b;
        nsfVar.e = ae0Var.c;
        nsfVar.c = 0;
        nsfVar.d = 0L;
        return nsfVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        int i2 = this.a;
        o9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        o9f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        o9f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        o9f.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        o9f.q(parcel, 6, 4);
        parcel.writeInt(i5);
        o9f.s(parcel, r);
    }
}
