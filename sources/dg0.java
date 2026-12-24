// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class dg0 extends c4 {
    public static final Parcelable.Creator<dg0> CREATOR = new t0f((byte) 2);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 2, this.a);
        vcf.l(parcel, 3, this.b);
        vcf.l(parcel, 4, this.c);
        vcf.l(parcel, 5, this.d);
        vcf.l(parcel, 6, this.e);
        vcf.l(parcel, 7, this.f);
        vcf.l(parcel, 8, this.h);
        vcf.s(parcel, r);
    }
}
