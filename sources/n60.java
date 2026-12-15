// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class n60 extends c4 {
    public static final Parcelable.Creator<n60> CREATOR = new wff(2);
    public final lz a;
    public final Boolean b;
    public final fmc c;
    public final mm9 d;

    public n60(String str, Boolean bool, String str2, String str3) {
        lz a;
        if (str == null) {
            a = null;
        } else {
            try {
                a = lz.a(str);
            } catch (csd | kz | lm9 e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        this.c = str2 == null ? null : fmc.a(str2);
        this.d = str3 != null ? mm9.a(str3) : null;
    }

    public final mm9 b() {
        mm9 mm9Var = this.d;
        if (mm9Var == null) {
            mm9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    return mm9.b;
                }
                return null;
            }
        }
        return mm9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n60)) {
            return false;
        }
        n60 n60Var = (n60) obj;
        return l6f.a(this.a, n60Var.a) && l6f.a(this.b, n60Var.b) && l6f.a(this.c, n60Var.c) && l6f.a(b(), n60Var.b());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, b()});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d);
        StringBuilder p = ft8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return o40.l(p, valueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        lz lzVar = this.a;
        q9f.l(parcel, 2, lzVar == null ? null : lzVar.a);
        q9f.a(parcel, 3, this.b);
        fmc fmcVar = this.c;
        q9f.l(parcel, 4, fmcVar == null ? null : fmcVar.a);
        mm9 b = b();
        q9f.l(parcel, 5, b != null ? b.a : null);
        q9f.s(parcel, r);
    }
}
