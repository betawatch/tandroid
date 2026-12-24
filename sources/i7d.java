// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class i7d extends c4 {
    public static final Parcelable.Creator<i7d> CREATOR = new fjf((byte) 9);
    public String a;
    public String b;
    public n4c c;
    public snc d;
    public snc e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 2, this.a);
        vcf.l(parcel, 3, this.b);
        vcf.k(parcel, 4, this.c, i);
        vcf.k(parcel, 5, this.d, i);
        vcf.k(parcel, 6, this.e, i);
        vcf.s(parcel, r);
    }
}
