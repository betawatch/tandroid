// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class bsf extends c4 {
    public static final Parcelable.Creator<bsf> CREATOR = new dvf((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static bsf b(jp3 jp3Var) {
        bsf bsfVar = new bsf();
        ae0 ae0Var = (ae0) jp3Var.b;
        bsfVar.a = ae0Var.a;
        bsfVar.b = ae0Var.b;
        bsfVar.e = ae0Var.c;
        bsfVar.c = 0;
        bsfVar.d = 0L;
        return bsfVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        int i2 = this.a;
        c9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        c9f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        c9f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        c9f.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        c9f.q(parcel, 6, 4);
        parcel.writeInt(i5);
        c9f.s(parcel, r);
    }
}
