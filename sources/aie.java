// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class aie extends c4 {
    public static final Parcelable.Creator<aie> CREATOR = new uhe((byte) 12);
    public final ste a;
    public final ste b;

    public aie(ste steVar, ste steVar2) {
        this.a = steVar;
        this.b = steVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof aie)) {
            return false;
        }
        aie aieVar = (aie) obj;
        return p9f.a(this.a, aieVar.a) && p9f.a(this.b, aieVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        ste steVar = this.a;
        vcf.c(parcel, 1, steVar == null ? null : steVar.p());
        ste steVar2 = this.b;
        vcf.c(parcel, 2, steVar2 != null ? steVar2.p() : null);
        vcf.s(parcel, r);
    }
}
