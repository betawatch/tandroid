// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class b60 extends c4 {
    public static final Parcelable.Creator<b60> CREATOR = new kbf(2);
    public final az a;
    public final Boolean b;
    public final uhc c;
    public final zi9 d;

    public b60(String str, Boolean bool, String str2, String str3) {
        az a;
        if (str == null) {
            a = null;
        } else {
            try {
                a = az.a(str);
            } catch (pnd | yi9 | zy e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        this.c = str2 == null ? null : uhc.a(str2);
        this.d = str3 != null ? zi9.a(str3) : null;
    }

    public final zi9 b() {
        zi9 zi9Var = this.d;
        if (zi9Var == null) {
            zi9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    return zi9.b;
                }
                return null;
            }
        }
        return zi9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b60)) {
            return false;
        }
        b60 b60Var = (b60) obj;
        return p1f.a(this.a, b60Var.a) && p1f.a(this.b, b60Var.b) && p1f.a(this.c, b60Var.c) && p1f.a(b(), b60Var.b());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, b()});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d);
        StringBuilder p = np8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return z00.k(p, valueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        az azVar = this.a;
        v4f.l(parcel, 2, azVar == null ? null : azVar.a);
        v4f.a(parcel, 3, this.b);
        uhc uhcVar = this.c;
        v4f.l(parcel, 4, uhcVar == null ? null : uhcVar.a);
        zi9 b = b();
        v4f.l(parcel, 5, b != null ? b.a : null);
        v4f.s(parcel, r);
    }
}
