// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class m60 extends c4 {
    public static final Parcelable.Creator<m60> CREATOR = new qdf(2);
    public final kz a;
    public final Boolean b;
    public final akc c;
    public final dl9 d;

    public m60(String str, Boolean bool, String str2, String str3) {
        kz a;
        if (str == null) {
            a = null;
        } else {
            try {
                a = kz.a(str);
            } catch (cl9 | jz | wpd e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        this.c = str2 == null ? null : akc.a(str2);
        this.d = str3 != null ? dl9.a(str3) : null;
    }

    public final dl9 b() {
        dl9 dl9Var = this.d;
        if (dl9Var == null) {
            dl9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    return dl9.b;
                }
                return null;
            }
        }
        return dl9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m60)) {
            return false;
        }
        m60 m60Var = (m60) obj;
        return d4f.a(this.a, m60Var.a) && d4f.a(this.b, m60Var.b) && d4f.a(this.c, m60Var.c) && d4f.a(b(), m60Var.b());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, b()});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d);
        StringBuilder p = zr8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return j10.k(p, valueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        kz kzVar = this.a;
        i7f.l(parcel, 2, kzVar == null ? null : kzVar.a);
        i7f.a(parcel, 3, this.b);
        akc akcVar = this.c;
        i7f.l(parcel, 4, akcVar == null ? null : akcVar.a);
        dl9 b = b();
        i7f.l(parcel, 5, b != null ? b.a : null);
        i7f.s(parcel, r);
    }
}
