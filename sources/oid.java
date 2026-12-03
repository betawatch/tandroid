// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class oid extends c4 {
    public static final Parcelable.Creator<oid> CREATOR = new egd((byte) 19);
    public final yle a;
    public final yle b;
    public final yle c;
    public final int d;

    public oid(yle yleVar, yle yleVar2, yle yleVar3, int i) {
        this.a = yleVar;
        this.b = yleVar2;
        this.c = yleVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof oid)) {
            return false;
        }
        oid oidVar = (oid) obj;
        return q1f.a(this.a, oidVar.a) && q1f.a(this.b, oidVar.b) && q1f.a(this.c, oidVar.c) && this.d == oidVar.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        yle yleVar = this.a;
        String b = lzd.b(yleVar == null ? null : yleVar.p());
        yle yleVar2 = this.b;
        String b2 = lzd.b(yleVar2 == null ? null : yleVar2.p());
        yle yleVar3 = this.c;
        String b3 = lzd.b(yleVar3 != null ? yleVar3.p() : null);
        StringBuilder l = utb.l("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        l.append(b3);
        l.append(", getPinUvAuthProtocol=");
        return dn9.l(l, this.d, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        yle yleVar = this.a;
        w4f.c(parcel, 1, yleVar == null ? null : yleVar.p());
        yle yleVar2 = this.b;
        w4f.c(parcel, 2, yleVar2 == null ? null : yleVar2.p());
        yle yleVar3 = this.c;
        w4f.c(parcel, 3, yleVar3 != null ? yleVar3.p() : null);
        w4f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        w4f.s(parcel, r);
    }
}
