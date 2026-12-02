// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class phd extends c4 {
    public static final Parcelable.Creator<phd> CREATOR = new ffd((byte) 19);
    public final zke a;
    public final zke b;
    public final zke c;
    public final int d;

    public phd(zke zkeVar, zke zkeVar2, zke zkeVar3, int i) {
        this.a = zkeVar;
        this.b = zkeVar2;
        this.c = zkeVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof phd)) {
            return false;
        }
        phd phdVar = (phd) obj;
        return s0f.a(this.a, phdVar.a) && s0f.a(this.b, phdVar.b) && s0f.a(this.c, phdVar.c) && this.d == phdVar.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        zke zkeVar = this.a;
        String b = lyd.b(zkeVar == null ? null : zkeVar.p());
        zke zkeVar2 = this.b;
        String b2 = lyd.b(zkeVar2 == null ? null : zkeVar2.p());
        zke zkeVar3 = this.c;
        String b3 = lyd.b(zkeVar3 != null ? zkeVar3.p() : null);
        StringBuilder m = psb.m("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        m.append(b3);
        m.append(", getPinUvAuthProtocol=");
        return nm9.k(m, this.d, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        zke zkeVar = this.a;
        y3f.c(parcel, 1, zkeVar == null ? null : zkeVar.p());
        zke zkeVar2 = this.b;
        y3f.c(parcel, 2, zkeVar2 == null ? null : zkeVar2.p());
        zke zkeVar3 = this.c;
        y3f.c(parcel, 3, zkeVar3 != null ? zkeVar3.p() : null);
        y3f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        y3f.s(parcel, r);
    }
}
