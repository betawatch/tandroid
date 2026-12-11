// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class tkd extends c4 {
    public static final Parcelable.Creator<tkd> CREATOR = new jid((byte) 19);
    public final doe a;
    public final doe b;
    public final doe c;
    public final int d;

    public tkd(doe doeVar, doe doeVar2, doe doeVar3, int i) {
        this.a = doeVar;
        this.b = doeVar2;
        this.c = doeVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof tkd)) {
            return false;
        }
        tkd tkdVar = (tkd) obj;
        return d4f.a(this.a, tkdVar.a) && d4f.a(this.b, tkdVar.b) && d4f.a(this.c, tkdVar.c) && this.d == tkdVar.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        doe doeVar = this.a;
        String b = q1e.b(doeVar == null ? null : doeVar.p());
        doe doeVar2 = this.b;
        String b2 = q1e.b(doeVar2 == null ? null : doeVar2.p());
        doe doeVar3 = this.c;
        String b3 = q1e.b(doeVar3 != null ? doeVar3.p() : null);
        StringBuilder l = gwb.l("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        l.append(b3);
        l.append(", getPinUvAuthProtocol=");
        return gp9.l(l, this.d, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        doe doeVar = this.a;
        i7f.c(parcel, 1, doeVar == null ? null : doeVar.p());
        doe doeVar2 = this.b;
        i7f.c(parcel, 2, doeVar2 == null ? null : doeVar2.p());
        doe doeVar3 = this.c;
        i7f.c(parcel, 3, doeVar3 != null ? doeVar3.p() : null);
        i7f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        i7f.s(parcel, r);
    }
}
