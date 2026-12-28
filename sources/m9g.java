// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class m9g extends c4 {
    public static final Parcelable.Creator<m9g> CREATOR = new f7g((byte) 19);
    public final rch a;
    public final rch b;
    public final rch c;
    public final int d;

    public m9g(rch rchVar, rch rchVar2, rch rchVar3, int i) {
        this.a = rchVar;
        this.b = rchVar2;
        this.c = rchVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m9g)) {
            return false;
        }
        m9g m9gVar = (m9g) obj;
        return tth.a(this.a, m9gVar.a) && tth.a(this.b, m9gVar.b) && tth.a(this.c, m9gVar.c) && this.d == m9gVar.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        rch rchVar = this.a;
        String b = grg.b(rchVar == null ? null : rchVar.p());
        rch rchVar2 = this.b;
        String b2 = grg.b(rchVar2 == null ? null : rchVar2.p());
        rch rchVar3 = this.c;
        String b3 = grg.b(rchVar3 != null ? rchVar3.p() : null);
        StringBuilder n = emb.n("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        n.append(b3);
        n.append(", getPinUvAuthProtocol=");
        return emb.k(n, this.d, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        rch rchVar = this.a;
        wwh.c(parcel, 1, rchVar == null ? null : rchVar.p());
        rch rchVar2 = this.b;
        wwh.c(parcel, 2, rchVar2 == null ? null : rchVar2.p());
        rch rchVar3 = this.c;
        wwh.c(parcel, 3, rchVar3 != null ? rchVar3.p() : null);
        wwh.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        wwh.s(parcel, r);
    }
}
