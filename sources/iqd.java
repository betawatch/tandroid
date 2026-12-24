// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
        return o9f.a(this.a, iqdVar.a) && o9f.a(this.b, iqdVar.b) && o9f.a(this.c, iqdVar.c) && this.d == iqdVar.d;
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
        int r = ucf.r(parcel, 20293);
        ste steVar = this.a;
        ucf.c(parcel, 1, steVar == null ? null : steVar.p());
        ste steVar2 = this.b;
        ucf.c(parcel, 2, steVar2 == null ? null : steVar2.p());
        ste steVar3 = this.c;
        ucf.c(parcel, 3, steVar3 != null ? steVar3.p() : null);
        ucf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        ucf.s(parcel, r);
    }
}
