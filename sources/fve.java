// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class fve extends c4 {
    public static final Parcelable.Creator<fve> CREATOR = new uhe((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public fve(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 2, this.b);
        vcf.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        vcf.l(parcel, 4, this.a);
        vcf.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        vcf.s(parcel, r);
    }
}
