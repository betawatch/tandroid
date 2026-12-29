// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class gdg extends c4 {
    public static final Parcelable.Creator<gdg> CREATOR = new zag((byte) 19);
    public final lgh a;
    public final lgh b;
    public final lgh c;
    public final int d;

    public gdg(lgh lghVar, lgh lghVar2, lgh lghVar3, int i) {
        this.a = lghVar;
        this.b = lghVar2;
        this.c = lghVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gdg)) {
            return false;
        }
        gdg gdgVar = (gdg) obj;
        return kxh.a(this.a, gdgVar.a) && kxh.a(this.b, gdgVar.b) && kxh.a(this.c, gdgVar.c) && this.d == gdgVar.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        lgh lghVar = this.a;
        String b = xug.b(lghVar == null ? null : lghVar.p());
        lgh lghVar2 = this.b;
        String b2 = xug.b(lghVar2 == null ? null : lghVar2.p());
        lgh lghVar3 = this.c;
        String b3 = xug.b(lghVar3 != null ? lghVar3.p() : null);
        StringBuilder n = mob.n("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        n.append(b3);
        n.append(", getPinUvAuthProtocol=");
        return mob.k(n, this.d, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        lgh lghVar = this.a;
        n0i.c(parcel, 1, lghVar == null ? null : lghVar.p());
        lgh lghVar2 = this.b;
        n0i.c(parcel, 2, lghVar2 == null ? null : lghVar2.p());
        lgh lghVar3 = this.c;
        n0i.c(parcel, 3, lghVar3 != null ? lghVar3.p() : null);
        n0i.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        n0i.s(parcel, r);
    }
}
