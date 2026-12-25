// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class pyd extends c4 {
    public static final Parcelable.Creator<pyd> CREATOR = new jwd((byte) 19);
    public final v1f a;
    public final v1f b;
    public final v1f c;
    public final int d;

    public pyd(v1f v1fVar, v1f v1fVar2, v1f v1fVar3, int i) {
        this.a = v1fVar;
        this.b = v1fVar2;
        this.c = v1fVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pyd)) {
            return false;
        }
        pyd pydVar = (pyd) obj;
        return lif.a(this.a, pydVar.a) && lif.a(this.b, pydVar.b) && lif.a(this.c, pydVar.c) && this.d == pydVar.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        v1f v1fVar = this.a;
        String b = zfe.b(v1fVar == null ? null : v1fVar.p());
        v1f v1fVar2 = this.b;
        String b2 = zfe.b(v1fVar2 == null ? null : v1fVar2.p());
        v1f v1fVar3 = this.c;
        String b3 = zfe.b(v1fVar3 != null ? v1fVar3.p() : null);
        StringBuilder m = bxb.m("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        m.append(b3);
        m.append(", getPinUvAuthProtocol=");
        return bxb.j(m, this.d, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        v1f v1fVar = this.a;
        nlf.c(parcel, 1, v1fVar == null ? null : v1fVar.p());
        v1f v1fVar2 = this.b;
        nlf.c(parcel, 2, v1fVar2 == null ? null : v1fVar2.p());
        v1f v1fVar3 = this.c;
        nlf.c(parcel, 3, v1fVar3 != null ? v1fVar3.p() : null);
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        nlf.s(parcel, r);
    }
}
