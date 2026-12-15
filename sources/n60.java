// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class n60 extends c4 {
    public static final Parcelable.Creator<n60> CREATOR = new sff(2);
    public final lz a;
    public final Boolean b;
    public final amc c;
    public final jm9 d;

    public n60(String str, Boolean bool, String str2, String str3) {
        lz a;
        if (str == null) {
            a = null;
        } else {
            try {
                a = lz.a(str);
            } catch (im9 | kz | yrd e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        this.c = str2 == null ? null : amc.a(str2);
        this.d = str3 != null ? jm9.a(str3) : null;
    }

    public final jm9 b() {
        jm9 jm9Var = this.d;
        if (jm9Var == null) {
            jm9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    return jm9.b;
                }
                return null;
            }
        }
        return jm9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n60)) {
            return false;
        }
        n60 n60Var = (n60) obj;
        return h6f.a(this.a, n60Var.a) && h6f.a(this.b, n60Var.b) && h6f.a(this.c, n60Var.c) && h6f.a(b(), n60Var.b());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, b()});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d);
        StringBuilder p = ct8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return o40.l(p, valueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        lz lzVar = this.a;
        m9f.l(parcel, 2, lzVar == null ? null : lzVar.a);
        m9f.a(parcel, 3, this.b);
        amc amcVar = this.c;
        m9f.l(parcel, 4, amcVar == null ? null : amcVar.a);
        jm9 b = b();
        m9f.l(parcel, 5, b != null ? b.a : null);
        m9f.s(parcel, r);
    }
}
