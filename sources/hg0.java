// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class hg0 extends c4 {
    public static final Parcelable.Creator<hg0> CREATOR = new t0f((byte) 27);
    public String a;
    public String b;
    public int c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 2, this.a);
        vcf.l(parcel, 3, this.b);
        int i2 = this.c;
        vcf.q(parcel, 4, 4);
        parcel.writeInt(i2);
        vcf.s(parcel, r);
    }
}
