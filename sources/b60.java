// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class b60 extends c4 {
    public static final Parcelable.Creator<b60> CREATOR = new lbf(2);
    public final az a;
    public final Boolean b;
    public final vhc c;
    public final aj9 d;

    public b60(String str, Boolean bool, String str2, String str3) {
        az a;
        if (str == null) {
            a = null;
        } else {
            try {
                a = az.a(str);
            } catch (qnd | zi9 | zy e) {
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
        if (!(obj instanceof b60)) {
            return false;
        }
        b60 b60Var = (b60) obj;
        return q1f.a(this.a, b60Var.a) && q1f.a(this.b, b60Var.b) && q1f.a(this.c, b60Var.c) && q1f.a(b(), b60Var.b());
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
        return z00.k(p, valueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        az azVar = this.a;
        w4f.l(parcel, 2, azVar == null ? null : azVar.a);
        w4f.a(parcel, 3, this.b);
        vhc vhcVar = this.c;
        w4f.l(parcel, 4, vhcVar == null ? null : vhcVar.a);
        aj9 b = b();
        w4f.l(parcel, 5, b != null ? b.a : null);
        w4f.s(parcel, r);
    }
}
