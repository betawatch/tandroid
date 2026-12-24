// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class kfc extends c4 {
    public static final Parcelable.Creator<kfc> CREATOR = new ynd((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        int i2 = this.a;
        vcf.q(parcel, 1, 4);
        parcel.writeInt(i2);
        vcf.l(parcel, 2, this.b);
        vcf.l(parcel, 3, this.c);
        vcf.s(parcel, r);
    }
}
