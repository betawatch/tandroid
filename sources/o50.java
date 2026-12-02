// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class o50 extends c4 {
    public static final Parcelable.Creator<o50> CREATOR = new laf(2);
    public final ny a;
    public final Boolean b;
    public final ahc c;
    public final ki9 d;

    public o50(String str, Boolean bool, String str2, String str3) {
        ny a;
        if (str == null) {
            a = null;
        } else {
            try {
                a = ny.a(str);
            } catch (ji9 | my | qmd e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        this.c = str2 == null ? null : ahc.a(str2);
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
        return s0f.a(this.a, o50Var.a) && s0f.a(this.b, o50Var.b) && s0f.a(this.c, o50Var.c) && s0f.a(b(), o50Var.b());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, b()});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d);
        StringBuilder p = zo8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return m00.k(p, valueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        ny nyVar = this.a;
        y3f.l(parcel, 2, nyVar == null ? null : nyVar.a);
        y3f.a(parcel, 3, this.b);
        ahc ahcVar = this.c;
        y3f.l(parcel, 4, ahcVar == null ? null : ahcVar.a);
        ki9 b = b();
        y3f.l(parcel, 5, b != null ? b.a : null);
        y3f.s(parcel, r);
    }
}
