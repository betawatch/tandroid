// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ohd extends c4 {
    public static final Parcelable.Creator<ohd> CREATOR = new efd((byte) 19);
    public final yke a;
    public final yke b;
    public final yke c;
    public final int d;

    public ohd(yke ykeVar, yke ykeVar2, yke ykeVar3, int i) {
        this.a = ykeVar;
        this.b = ykeVar2;
        this.c = ykeVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ohd)) {
            return false;
        }
        ohd ohdVar = (ohd) obj;
        return r0f.a(this.a, ohdVar.a) && r0f.a(this.b, ohdVar.b) && r0f.a(this.c, ohdVar.c) && this.d == ohdVar.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        yke ykeVar = this.a;
        String b = kyd.b(ykeVar == null ? null : ykeVar.p());
        yke ykeVar2 = this.b;
        String b2 = kyd.b(ykeVar2 == null ? null : ykeVar2.p());
        yke ykeVar3 = this.c;
        String b3 = kyd.b(ykeVar3 != null ? ykeVar3.p() : null);
        StringBuilder m = nsb.m("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        m.append(b3);
        m.append(", getPinUvAuthProtocol=");
        return mm9.k(m, this.d, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        yke ykeVar = this.a;
        x3f.c(parcel, 1, ykeVar == null ? null : ykeVar.p());
        yke ykeVar2 = this.b;
        x3f.c(parcel, 2, ykeVar2 == null ? null : ykeVar2.p());
        yke ykeVar3 = this.c;
        x3f.c(parcel, 3, ykeVar3 != null ? ykeVar3.p() : null);
        x3f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        x3f.s(parcel, r);
    }
}
