// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class jw7 extends c4 {
    public static final Parcelable.Creator<jw7> CREATOR = new zyf((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public jw7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 2, this.a);
        vcf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        vcf.l(parcel, 4, this.c);
        vcf.s(parcel, r);
    }
}
