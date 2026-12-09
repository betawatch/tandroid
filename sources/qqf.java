// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qqf extends c4 {
    public static final Parcelable.Creator<qqf> CREATOR = new stf((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static qqf b(xo3 xo3Var) {
        qqf qqfVar = new qqf();
        zd0 zd0Var = (zd0) xo3Var.b;
        qqfVar.a = zd0Var.a;
        qqfVar.b = zd0Var.b;
        qqfVar.e = zd0Var.c;
        qqfVar.c = 0;
        qqfVar.d = 0L;
        return qqfVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        int i2 = this.a;
        r7f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        r7f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        r7f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        r7f.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        r7f.q(parcel, 6, 4);
        parcel.writeInt(i5);
        r7f.s(parcel, r);
    }
}
