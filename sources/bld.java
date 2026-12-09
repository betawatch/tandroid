// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class bld extends c4 {
    public static final Parcelable.Creator<bld> CREATOR = new rid((byte) 19);
    public final loe a;
    public final loe b;
    public final loe c;
    public final int d;

    public bld(loe loeVar, loe loeVar2, loe loeVar3, int i) {
        this.a = loeVar;
        this.b = loeVar2;
        this.c = loeVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bld)) {
            return false;
        }
        bld bldVar = (bld) obj;
        return m4f.a(this.a, bldVar.a) && m4f.a(this.b, bldVar.b) && m4f.a(this.c, bldVar.c) && this.d == bldVar.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        loe loeVar = this.a;
        String b = x1e.b(loeVar == null ? null : loeVar.p());
        loe loeVar2 = this.b;
        String b2 = x1e.b(loeVar2 == null ? null : loeVar2.p());
        loe loeVar3 = this.c;
        String b3 = x1e.b(loeVar3 != null ? loeVar3.p() : null);
        StringBuilder l = kwb.l("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        l.append(b3);
        l.append(", getPinUvAuthProtocol=");
        return op9.l(l, this.d, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        loe loeVar = this.a;
        r7f.c(parcel, 1, loeVar == null ? null : loeVar.p());
        loe loeVar2 = this.b;
        r7f.c(parcel, 2, loeVar2 == null ? null : loeVar2.p());
        loe loeVar3 = this.c;
        r7f.c(parcel, 3, loeVar3 != null ? loeVar3.p() : null);
        r7f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        r7f.s(parcel, r);
    }
}
