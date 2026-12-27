// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qhf extends c4 {
    public static final Parcelable.Creator<qhf> CREATOR = new kff((byte) 19);
    public final vkg a;
    public final vkg b;
    public final vkg c;
    public final int d;

    public qhf(vkg vkgVar, vkg vkgVar2, vkg vkgVar3, int i) {
        this.a = vkgVar;
        this.b = vkgVar2;
        this.c = vkgVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qhf)) {
            return false;
        }
        qhf qhfVar = (qhf) obj;
        return m1h.a(this.a, qhfVar.a) && m1h.a(this.b, qhfVar.b) && m1h.a(this.c, qhfVar.c) && this.d == qhfVar.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        vkg vkgVar = this.a;
        String b = dzf.b(vkgVar == null ? null : vkgVar.p());
        vkg vkgVar2 = this.b;
        String b2 = dzf.b(vkgVar2 == null ? null : vkgVar2.p());
        vkg vkgVar3 = this.c;
        String b3 = dzf.b(vkgVar3 != null ? vkgVar3.p() : null);
        StringBuilder m = uwb.m("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        m.append(b3);
        m.append(", getPinUvAuthProtocol=");
        return uwb.j(m, this.d, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        vkg vkgVar = this.a;
        s4h.c(parcel, 1, vkgVar == null ? null : vkgVar.p());
        vkg vkgVar2 = this.b;
        s4h.c(parcel, 2, vkgVar2 == null ? null : vkgVar2.p());
        vkg vkgVar3 = this.c;
        s4h.c(parcel, 3, vkgVar3 != null ? vkgVar3.p() : null);
        s4h.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        s4h.s(parcel, r);
    }
}
