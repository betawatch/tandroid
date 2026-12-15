// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class lsf extends c4 {
    public static final Parcelable.Creator<lsf> CREATOR = new nvf((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static lsf b(lp3 lp3Var) {
        lsf lsfVar = new lsf();
        ae0 ae0Var = (ae0) lp3Var.b;
        lsfVar.a = ae0Var.a;
        lsfVar.b = ae0Var.b;
        lsfVar.e = ae0Var.c;
        lsfVar.c = 0;
        lsfVar.d = 0L;
        return lsfVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        int i2 = this.a;
        m9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        m9f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        m9f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        m9f.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        m9f.q(parcel, 6, 4);
        parcel.writeInt(i5);
        m9f.s(parcel, r);
    }
}
