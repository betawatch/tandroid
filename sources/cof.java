// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class cof extends c4 {
    public static final Parcelable.Creator<cof> CREATOR = new erf((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static cof b(no3 no3Var) {
        cof cofVar = new cof();
        od0 od0Var = (od0) no3Var.b;
        cofVar.a = od0Var.a;
        cofVar.b = od0Var.b;
        cofVar.e = od0Var.c;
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
