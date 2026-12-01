// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class o50 extends c4 {
    public static final Parcelable.Creator<o50> CREATOR = new kaf(2);
    public final ny a;
    public final Boolean b;
    public final xgc c;
    public final ki9 d;

    public o50(String str, Boolean bool, String str2, String str3) {
        ny a;
        if (str == null) {
            a = null;
        } else {
            try {
                a = ny.a(str);
            } catch (ji9 | my | pmd e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        this.c = str2 == null ? null : xgc.a(str2);
        this.d = str3 != null ? ki9.a(str3) : null;
    }

    public final ki9 b() {
        ki9 ki9Var = this.d;
        if (ki9Var == null) {
            ki9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    return ki9.b;
                }
                return null;
            }
        }
        return ki9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o50)) {
            return false;
        }
        o50 o50Var = (o50) obj;
        return r0f.a(this.a, o50Var.a) && r0f.a(this.b, o50Var.b) && r0f.a(this.c, o50Var.c) && r0f.a(b(), o50Var.b());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, b()});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d);
        StringBuilder p = yo8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return m00.k(p, valueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        ny nyVar = this.a;
        x3f.l(parcel, 2, nyVar == null ? null : nyVar.a);
        x3f.a(parcel, 3, this.b);
        xgc xgcVar = this.c;
        x3f.l(parcel, 4, xgcVar == null ? null : xgcVar.a);
        ki9 b = b();
        x3f.l(parcel, 5, b != null ? b.a : null);
        x3f.s(parcel, r);
    }
}
