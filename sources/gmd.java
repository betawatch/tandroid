// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class gmd extends c4 {
    public static final Parcelable.Creator<gmd> CREATOR = new fkd((byte) 12);
    public final int a;
    public final kv2 b;
    public final pmd c;

    public gmd(int i, kv2 kv2Var, pmd pmdVar) {
        this.a = i;
        this.b = kv2Var;
        this.c = pmdVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        vcf.k(parcel, 2, this.b, i);
        vcf.k(parcel, 3, this.c, i);
        vcf.s(parcel, r);
    }
}
