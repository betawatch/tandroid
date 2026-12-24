// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class a6f extends c4 {
    public static final Parcelable.Creator<a6f> CREATOR = new t0f((byte) 17);
    public Bundle a;
    public vb4[] b;
    public int c;
    public mv2 d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.b(parcel, 1, this.a);
        vcf.o(parcel, 2, this.b, i);
        int i2 = this.c;
        vcf.q(parcel, 3, 4);
        parcel.writeInt(i2);
        vcf.k(parcel, 4, this.d, i);
        vcf.s(parcel, r);
    }
}
