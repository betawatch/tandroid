// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class cof extends c4 {
    public static final Parcelable.Creator<cof> CREATOR = new erf((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static cof b(oo3 oo3Var) {
        cof cofVar = new cof();
        pd0 pd0Var = (pd0) oo3Var.b;
        cofVar.a = pd0Var.a;
        cofVar.b = pd0Var.b;
        cofVar.e = pd0Var.c;
        cofVar.c = 0;
        cofVar.d = 0L;
        return cofVar;
    }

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
        long j = this.d;
        v4f.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        v4f.q(parcel, 6, 4);
        parcel.writeInt(i5);
        v4f.s(parcel, r);
    }
}
