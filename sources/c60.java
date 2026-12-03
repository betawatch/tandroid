// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class c60 extends c4 {
    public static final Parcelable.Creator<c60> CREATOR = new kbf(2);
    public final bz a;
    public final Boolean b;
    public final vhc c;
    public final aj9 d;

    public c60(String str, Boolean bool, String str2, String str3) {
        bz a;
        if (str == null) {
            a = null;
        } else {
            try {
                a = bz.a(str);
            } catch (az | pnd | zi9 e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        this.c = str2 == null ? null : vhc.a(str2);
        this.d = str3 != null ? aj9.a(str3) : null;
    }

    public final aj9 b() {
        aj9 aj9Var = this.d;
        if (aj9Var == null) {
            aj9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    return aj9.b;
                }
                return null;
            }
        }
        return aj9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c60)) {
            return false;
        }
        c60 c60Var = (c60) obj;
        return p1f.a(this.a, c60Var.a) && p1f.a(this.b, c60Var.b) && p1f.a(this.c, c60Var.c) && p1f.a(b(), c60Var.b());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, b()});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d);
        StringBuilder p = op8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return a10.k(p, valueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        bz bzVar = this.a;
        v4f.l(parcel, 2, bzVar == null ? null : bzVar.a);
        v4f.a(parcel, 3, this.b);
        vhc vhcVar = this.c;
        v4f.l(parcel, 4, vhcVar == null ? null : vhcVar.a);
        aj9 b = b();
        v4f.l(parcel, 5, b != null ? b.a : null);
        v4f.s(parcel, r);
    }
}
