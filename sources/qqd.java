// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class qqd extends c4 {
    public static final Parcelable.Creator<qqd> CREATOR = new ynd(20);
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public qqd(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 2, this.a);
        vcf.l(parcel, 3, this.b);
        vcf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        vcf.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        vcf.s(parcel, r);
    }
}
