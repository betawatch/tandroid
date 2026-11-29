// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class e60 extends c4 {
    public static final Parcelable.Creator<e60> CREATOR = new c8f(2);
    public final bz a;
    public final Boolean b;
    public final wec c;
    public final jg9 d;

    public e60(String str, Boolean bool, String str2, String str3) {
        bz a;
        if (str == null) {
            a = null;
        } else {
            try {
                a = bz.a(str);
            } catch (az | gkd | ig9 e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        this.c = str2 == null ? null : wec.a(str2);
        this.d = str3 != null ? jg9.a(str3) : null;
    }

    public final jg9 b() {
        jg9 jg9Var = this.d;
        if (jg9Var == null) {
            jg9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    return jg9.b;
                }
                return null;
            }
        }
        return jg9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e60)) {
            return false;
        }
        e60 e60Var = (e60) obj;
        return fye.a(this.a, e60Var.a) && fye.a(this.b, e60Var.b) && fye.a(this.c, e60Var.c) && fye.a(b(), e60Var.b());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, b()});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d);
        StringBuilder p = um8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return b10.k(p, valueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        bz bzVar = this.a;
        m1f.l(parcel, 2, bzVar == null ? null : bzVar.a);
        m1f.a(parcel, 3, this.b);
        wec wecVar = this.c;
        m1f.l(parcel, 4, wecVar == null ? null : wecVar.a);
        jg9 b = b();
        m1f.l(parcel, 5, b != null ? b.a : null);
        m1f.s(parcel, r);
    }
}
