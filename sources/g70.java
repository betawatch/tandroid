// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class g70 extends c4 {
    public static final Parcelable.Creator<g70> CREATOR = new w5i(2);
    public final b00 a;
    public final Boolean b;
    public final paf c;
    public final jn9 d;

    public g70(String str, Boolean bool, String str2, String str3) {
        b00 a;
        if (str == null) {
            a = null;
        } else {
            try {
                a = b00.a(str);
            } catch (a00 | gig | in9 e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        this.c = str2 == null ? null : paf.a(str2);
        this.d = str3 != null ? jn9.a(str3) : null;
    }

    public final jn9 b() {
        jn9 jn9Var = this.d;
        if (jn9Var == null) {
            jn9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    return jn9.b;
                }
                return null;
            }
        }
        return jn9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g70)) {
            return false;
        }
        g70 g70Var = (g70) obj;
        return kxh.a(this.a, g70Var.a) && kxh.a(this.b, g70Var.b) && kxh.a(this.c, g70Var.c) && kxh.a(b(), g70Var.b());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, b()});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d);
        StringBuilder p = nu8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return h50.k(p, valueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        b00 b00Var = this.a;
        n0i.l(parcel, 2, b00Var == null ? null : b00Var.a);
        n0i.a(parcel, 3, this.b);
        paf pafVar = this.c;
        n0i.l(parcel, 4, pafVar == null ? null : pafVar.a);
        jn9 b = b();
        n0i.l(parcel, 5, b != null ? b.a : null);
        n0i.s(parcel, r);
    }
}
