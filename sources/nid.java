// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class nid extends c4 {
    public static final Parcelable.Creator<nid> CREATOR = new dgd((byte) 19);
    public final xle a;
    public final xle b;
    public final xle c;
    public final int d;

    public nid(xle xleVar, xle xleVar2, xle xleVar3, int i) {
        this.a = xleVar;
        this.b = xleVar2;
        this.c = xleVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nid)) {
            return false;
        }
        nid nidVar = (nid) obj;
        return p1f.a(this.a, nidVar.a) && p1f.a(this.b, nidVar.b) && p1f.a(this.c, nidVar.c) && this.d == nidVar.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        xle xleVar = this.a;
        String b = kzd.b(xleVar == null ? null : xleVar.p());
        xle xleVar2 = this.b;
        String b2 = kzd.b(xleVar2 == null ? null : xleVar2.p());
        xle xleVar3 = this.c;
        String b3 = kzd.b(xleVar3 != null ? xleVar3.p() : null);
        StringBuilder l = zzb.l("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        l.append(b3);
        l.append(", getPinUvAuthProtocol=");
        return ep9.k(l, this.d, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        xle xleVar = this.a;
        v4f.c(parcel, 1, xleVar == null ? null : xleVar.p());
        xle xleVar2 = this.b;
        v4f.c(parcel, 2, xleVar2 == null ? null : xleVar2.p());
        xle xleVar3 = this.c;
        v4f.c(parcel, 3, xleVar3 != null ? xleVar3.p() : null);
        v4f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        v4f.s(parcel, r);
    }
}
