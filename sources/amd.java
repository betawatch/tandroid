// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class amd extends c4 {
    public static final Parcelable.Creator<amd> CREATOR = new fkd((byte) 11);
    public final int a;
    public final nmd b;

    public amd(int i, nmd nmdVar) {
        this.a = i;
        this.b = nmdVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        vcf.k(parcel, 2, this.b, i);
        vcf.s(parcel, r);
    }
}
