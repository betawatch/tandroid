// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class dnf extends c4 {
    public static final Parcelable.Creator<dnf> CREATOR = new fqf((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static dnf b(un3 un3Var) {
        dnf dnfVar = new dnf();
        bd0 bd0Var = (bd0) un3Var.b;
        dnfVar.a = bd0Var.a;
        dnfVar.b = bd0Var.b;
        dnfVar.e = bd0Var.c;
        dnfVar.c = 0;
        dnfVar.d = 0L;
        return dnfVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        int i2 = this.a;
        y3f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        y3f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        y3f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        y3f.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        y3f.q(parcel, 6, 4);
        parcel.writeInt(i5);
        y3f.s(parcel, r);
    }
}
