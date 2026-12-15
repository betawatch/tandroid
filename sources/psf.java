// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class psf extends c4 {
    public static final Parcelable.Creator<psf> CREATOR = new rvf((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static psf b(lp3 lp3Var) {
        psf psfVar = new psf();
        ae0 ae0Var = (ae0) lp3Var.b;
        psfVar.a = ae0Var.a;
        psfVar.b = ae0Var.b;
        psfVar.e = ae0Var.c;
        psfVar.c = 0;
        psfVar.d = 0L;
        return psfVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        int i2 = this.a;
        q9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        q9f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        q9f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        q9f.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        q9f.q(parcel, 6, 4);
        parcel.writeInt(i5);
        q9f.s(parcel, r);
    }
}
