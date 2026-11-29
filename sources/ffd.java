// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ffd extends c4 {
    public static final Parcelable.Creator<ffd> CREATOR = new vcd((byte) 19);
    public final qie a;
    public final qie b;
    public final qie c;
    public final int d;

    public ffd(qie qieVar, qie qieVar2, qie qieVar3, int i) {
        this.a = qieVar;
        this.b = qieVar2;
        this.c = qieVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ffd)) {
            return false;
        }
        ffd ffdVar = (ffd) obj;
        return fye.a(this.a, ffdVar.a) && fye.a(this.b, ffdVar.b) && fye.a(this.c, ffdVar.c) && this.d == ffdVar.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        qie qieVar = this.a;
        String b = awd.b(qieVar == null ? null : qieVar.p());
        qie qieVar2 = this.b;
        String b2 = awd.b(qieVar2 == null ? null : qieVar2.p());
        qie qieVar3 = this.c;
        String b3 = awd.b(qieVar3 != null ? qieVar3.p() : null);
        StringBuilder l = yqb.l("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        l.append(b3);
        l.append(", getPinUvAuthProtocol=");
        return mk9.l(l, this.d, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        qie qieVar = this.a;
        m1f.c(parcel, 1, qieVar == null ? null : qieVar.p());
        qie qieVar2 = this.b;
        m1f.c(parcel, 2, qieVar2 == null ? null : qieVar2.p());
        qie qieVar3 = this.c;
        m1f.c(parcel, 3, qieVar3 != null ? qieVar3.p() : null);
        m1f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        m1f.s(parcel, r);
    }
}
