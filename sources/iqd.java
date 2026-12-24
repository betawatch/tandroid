// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class iqd extends c4 {
    public static final Parcelable.Creator<iqd> CREATOR = new ynd((byte) 19);
    public final ste a;
    public final ste b;
    public final ste c;
    public final int d;

    public iqd(ste steVar, ste steVar2, ste steVar3, int i) {
        this.a = steVar;
        this.b = steVar2;
        this.c = steVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof iqd)) {
            return false;
        }
        iqd iqdVar = (iqd) obj;
        return p9f.a(this.a, iqdVar.a) && p9f.a(this.b, iqdVar.b) && p9f.a(this.c, iqdVar.c) && this.d == iqdVar.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        ste steVar = this.a;
        String b = e7e.b(steVar == null ? null : steVar.p());
        ste steVar2 = this.b;
        String b2 = e7e.b(steVar2 == null ? null : steVar2.p());
        ste steVar3 = this.c;
        String b3 = e7e.b(steVar3 != null ? steVar3.p() : null);
        StringBuilder l = m0c.l("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        l.append(b3);
        l.append(", getPinUvAuthProtocol=");
        return nu9.l(l, this.d, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        ste steVar = this.a;
        vcf.c(parcel, 1, steVar == null ? null : steVar.p());
        ste steVar2 = this.b;
        vcf.c(parcel, 2, steVar2 == null ? null : steVar2.p());
        ste steVar3 = this.c;
        vcf.c(parcel, 3, steVar3 != null ? steVar3.p() : null);
        vcf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        vcf.s(parcel, r);
    }
}
