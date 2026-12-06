// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class h60 extends c4 {
    public static final Parcelable.Creator<h60> CREATOR = new fdf(2);
    public final gz a;
    public final Boolean b;
    public final rjc c;
    public final rk9 d;

    public h60(String str, Boolean bool, String str2, String str3) {
        gz a;
        if (str == null) {
            a = null;
        } else {
            try {
                a = gz.a(str);
            } catch (fz | kpd | qk9 e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        this.c = str2 == null ? null : rjc.a(str2);
        this.d = str3 != null ? rk9.a(str3) : null;
    }

    public final rk9 b() {
        rk9 rk9Var = this.d;
        if (rk9Var == null) {
            rk9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    return rk9.b;
                }
                return null;
            }
        }
        return rk9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h60)) {
            return false;
        }
        h60 h60Var = (h60) obj;
        return o3f.a(this.a, h60Var.a) && o3f.a(this.b, h60Var.b) && o3f.a(this.c, h60Var.c) && o3f.a(b(), h60Var.b());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, b()});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d);
        StringBuilder p = er8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return f10.k(p, valueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        gz gzVar = this.a;
        u6f.l(parcel, 2, gzVar == null ? null : gzVar.a);
        u6f.a(parcel, 3, this.b);
        rjc rjcVar = this.c;
        u6f.l(parcel, 4, rjcVar == null ? null : rjcVar.a);
        rk9 b = b();
        u6f.l(parcel, 5, b != null ? b.a : null);
        u6f.s(parcel, r);
    }
}
