// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class cg0 extends c4 {
    public static final Parcelable.Creator<cg0> CREATOR = new t0f((byte) 9);
    public double a;
    public double b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        double d = this.a;
        vcf.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        vcf.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        vcf.s(parcel, r);
    }
}
