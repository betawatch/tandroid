// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class fjd extends c4 {
    public static final Parcelable.Creator<fjd> CREATOR = new w47((byte) 22);
    public final int a;
    public final String b;
    public final int c;

    public fjd(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        vcf.l(parcel, 2, this.b);
        vcf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        vcf.s(parcel, r);
    }
}
