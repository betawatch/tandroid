// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class and extends c4 {
    public static final Parcelable.Creator<and> CREATOR = new qkd((byte) 19);
    public final kqe a;
    public final kqe b;
    public final kqe c;
    public final int d;

    public and(kqe kqeVar, kqe kqeVar2, kqe kqeVar3, int i) {
        this.a = kqeVar;
        this.b = kqeVar2;
        this.c = kqeVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof and)) {
            return false;
        }
        and andVar = (and) obj;
        return l6f.a(this.a, andVar.a) && l6f.a(this.b, andVar.b) && l6f.a(this.c, andVar.c) && this.d == andVar.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        kqe kqeVar = this.a;
        String b = w3e.b(kqeVar == null ? null : kqeVar.p());
        kqe kqeVar2 = this.b;
        String b2 = w3e.b(kqeVar2 == null ? null : kqeVar2.p());
        kqe kqeVar3 = this.c;
        String b3 = w3e.b(kqeVar3 != null ? kqeVar3.p() : null);
        StringBuilder l = n4c.l("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        l.append(b3);
        l.append(", getPinUvAuthProtocol=");
        return ss9.k(l, this.d, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        kqe kqeVar = this.a;
        q9f.c(parcel, 1, kqeVar == null ? null : kqeVar.p());
        kqe kqeVar2 = this.b;
        q9f.c(parcel, 2, kqeVar2 == null ? null : kqeVar2.p());
        kqe kqeVar3 = this.c;
        q9f.c(parcel, 3, kqeVar3 != null ? kqeVar3.p() : null);
        q9f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        q9f.s(parcel, r);
    }
}
