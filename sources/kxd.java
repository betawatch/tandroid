// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class kxd extends c4 {
    public static final Parcelable.Creator<kxd> CREATOR = new evd((byte) 19);
    public final q0f a;
    public final q0f b;
    public final q0f c;
    public final int d;

    public kxd(q0f q0fVar, q0f q0fVar2, q0f q0fVar3, int i) {
        this.a = q0fVar;
        this.b = q0fVar2;
        this.c = q0fVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kxd)) {
            return false;
        }
        kxd kxdVar = (kxd) obj;
        return ghf.a(this.a, kxdVar.a) && ghf.a(this.b, kxdVar.b) && ghf.a(this.c, kxdVar.c) && this.d == kxdVar.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        q0f q0fVar = this.a;
        String b = oee.b(q0fVar == null ? null : q0fVar.p());
        q0f q0fVar2 = this.b;
        String b2 = oee.b(q0fVar2 == null ? null : q0fVar2.p());
        q0f q0fVar3 = this.c;
        String b3 = oee.b(q0fVar3 != null ? q0fVar3.p() : null);
        StringBuilder j = cyb.j("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        j.append(b3);
        j.append(", getPinUvAuthProtocol=");
        return cyb.h(j, this.d, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        q0f q0fVar = this.a;
        hkf.c(parcel, 1, q0fVar == null ? null : q0fVar.p());
        q0f q0fVar2 = this.b;
        hkf.c(parcel, 2, q0fVar2 == null ? null : q0fVar2.p());
        q0f q0fVar3 = this.c;
        hkf.c(parcel, 3, q0fVar3 != null ? q0fVar3.p() : null);
        hkf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        hkf.s(parcel, r);
    }
}
