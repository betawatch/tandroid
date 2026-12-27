// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class fjf extends c4 {
    public static final Parcelable.Creator<fjf> CREATOR = new zgf((byte) 19);
    public final kmg a;
    public final kmg b;
    public final kmg c;
    public final int d;

    public fjf(kmg kmgVar, kmg kmgVar2, kmg kmgVar3, int i) {
        this.a = kmgVar;
        this.b = kmgVar2;
        this.c = kmgVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fjf)) {
            return false;
        }
        fjf fjfVar = (fjf) obj;
        return a3h.a(this.a, fjfVar.a) && a3h.a(this.b, fjfVar.b) && a3h.a(this.c, fjfVar.c) && this.d == fjfVar.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        kmg kmgVar = this.a;
        String b = o0g.b(kmgVar == null ? null : kmgVar.p());
        kmg kmgVar2 = this.b;
        String b2 = o0g.b(kmgVar2 == null ? null : kmgVar2.p());
        kmg kmgVar3 = this.c;
        String b3 = o0g.b(kmgVar3 != null ? kmgVar3.p() : null);
        StringBuilder m = ayb.m("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        m.append(b3);
        m.append(", getPinUvAuthProtocol=");
        return ayb.j(m, this.d, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        kmg kmgVar = this.a;
        g6h.c(parcel, 1, kmgVar == null ? null : kmgVar.p());
        kmg kmgVar2 = this.b;
        g6h.c(parcel, 2, kmgVar2 == null ? null : kmgVar2.p());
        kmg kmgVar3 = this.c;
        g6h.c(parcel, 3, kmgVar3 != null ? kmgVar3.p() : null);
        g6h.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        g6h.s(parcel, r);
    }
}
