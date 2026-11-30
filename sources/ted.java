// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ted extends c4 {
    public static final Parcelable.Creator<ted> CREATOR = new jcd((byte) 19);
    public final die a;
    public final die b;
    public final die c;
    public final int d;

    public ted(die dieVar, die dieVar2, die dieVar3, int i) {
        this.a = dieVar;
        this.b = dieVar2;
        this.c = dieVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ted)) {
            return false;
        }
        ted tedVar = (ted) obj;
        return txe.a(this.a, tedVar.a) && txe.a(this.b, tedVar.b) && txe.a(this.c, tedVar.c) && this.d == tedVar.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        die dieVar = this.a;
        String b = ivd.b(dieVar == null ? null : dieVar.p());
        die dieVar2 = this.b;
        String b2 = ivd.b(dieVar2 == null ? null : dieVar2.p());
        die dieVar3 = this.c;
        String b3 = ivd.b(dieVar3 != null ? dieVar3.p() : null);
        StringBuilder l = mqb.l("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        l.append(b3);
        l.append(", getPinUvAuthProtocol=");
        return ck9.l(l, this.d, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        die dieVar = this.a;
        a1f.c(parcel, 1, dieVar == null ? null : dieVar.p());
        die dieVar2 = this.b;
        a1f.c(parcel, 2, dieVar2 == null ? null : dieVar2.p());
        die dieVar3 = this.c;
        a1f.c(parcel, 3, dieVar3 != null ? dieVar3.p() : null);
        a1f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        a1f.s(parcel, r);
    }
}
