// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class cnf extends c4 {
    public static final Parcelable.Creator<cnf> CREATOR = new eqf((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static cnf b(vn3 vn3Var) {
        cnf cnfVar = new cnf();
        bd0 bd0Var = (bd0) vn3Var.b;
        cnfVar.a = bd0Var.a;
        cnfVar.b = bd0Var.b;
        cnfVar.e = bd0Var.c;
        cnfVar.c = 0;
        cnfVar.d = 0L;
        return cnfVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        int i2 = this.a;
        x3f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        x3f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        x3f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        x3f.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        x3f.q(parcel, 6, 4);
        parcel.writeInt(i5);
        x3f.s(parcel, r);
    }
}
