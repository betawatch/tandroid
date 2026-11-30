// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class e50 extends c4 {
    public static final Parcelable.Creator<e50> CREATOR = new i9f(2);
    public final ay a;
    public final Boolean b;
    public final sfc c;
    public final gh9 d;

    public e50(String str, Boolean bool, String str2, String str3) {
        ay a;
        if (str == null) {
            a = null;
        } else {
            try {
                a = ay.a(str);
            } catch (fh9 | mld | zx e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        this.c = str2 == null ? null : sfc.a(str2);
        this.d = str3 != null ? gh9.a(str3) : null;
    }

    public final gh9 b() {
        gh9 gh9Var = this.d;
        if (gh9Var == null) {
            gh9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    return gh9.b;
                }
                return null;
            }
        }
        return gh9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e50)) {
            return false;
        }
        e50 e50Var = (e50) obj;
        return nze.a(this.a, e50Var.a) && nze.a(this.b, e50Var.b) && nze.a(this.c, e50Var.c) && nze.a(b(), e50Var.b());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, b()});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d);
        StringBuilder p = tn8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return b00.k(p, valueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        ay ayVar = this.a;
        u2f.l(parcel, 2, ayVar == null ? null : ayVar.a);
        u2f.a(parcel, 3, this.b);
        sfc sfcVar = this.c;
        u2f.l(parcel, 4, sfcVar == null ? null : sfcVar.a);
        gh9 b = b();
        u2f.l(parcel, 5, b != null ? b.a : null);
        u2f.s(parcel, r);
    }
}
