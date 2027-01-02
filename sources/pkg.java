// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pkg extends e4 {
    public static final Parcelable.Creator<pkg> CREATOR = new jig((byte) 19);
    public final tnh a;
    public final tnh b;
    public final tnh c;
    public final int d;

    public pkg(tnh tnhVar, tnh tnhVar2, tnh tnhVar3, int i) {
        this.a = tnhVar;
        this.b = tnhVar2;
        this.c = tnhVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pkg)) {
            return false;
        }
        pkg pkgVar = (pkg) obj;
        return y5i.a(this.a, pkgVar.a) && y5i.a(this.b, pkgVar.b) && y5i.a(this.c, pkgVar.c) && this.d == pkgVar.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        tnh tnhVar = this.a;
        String b = n2h.b(tnhVar == null ? null : tnhVar.p());
        tnh tnhVar2 = this.b;
        String b2 = n2h.b(tnhVar2 == null ? null : tnhVar2.p());
        tnh tnhVar3 = this.c;
        String b3 = n2h.b(tnhVar3 != null ? tnhVar3.p() : null);
        StringBuilder n = dja.n("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        n.append(b3);
        n.append(", getPinUvAuthProtocol=");
        return dja.k(n, this.d, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        tnh tnhVar = this.a;
        c9i.c(parcel, 1, tnhVar == null ? null : tnhVar.p());
        tnh tnhVar2 = this.b;
        c9i.c(parcel, 2, tnhVar2 == null ? null : tnhVar2.p());
        tnh tnhVar3 = this.c;
        c9i.c(parcel, 3, tnhVar3 != null ? tnhVar3.p() : null);
        c9i.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        c9i.s(parcel, r);
    }
}
