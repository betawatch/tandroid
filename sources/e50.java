// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class e50 extends c4 {
    public static final Parcelable.Creator<e50> CREATOR = new q7f(2);
    public final ay a;
    public final Boolean b;
    public final lec c;
    public final zf9 d;

    public e50(String str, Boolean bool, String str2, String str3) {
        ay a;
        if (str == null) {
            a = null;
        } else {
            try {
                a = ay.a(str);
            } catch (ujd | yf9 | zx e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        this.c = str2 == null ? null : lec.a(str2);
        this.d = str3 != null ? zf9.a(str3) : null;
    }

    public final zf9 b() {
        zf9 zf9Var = this.d;
        if (zf9Var == null) {
            zf9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    return zf9.b;
                }
                return null;
            }
        }
        return zf9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e50)) {
            return false;
        }
        e50 e50Var = (e50) obj;
        return txe.a(this.a, e50Var.a) && txe.a(this.b, e50Var.b) && txe.a(this.c, e50Var.c) && txe.a(b(), e50Var.b());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, b()});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d);
        StringBuilder p = km8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return b00.k(p, valueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        ay ayVar = this.a;
        a1f.l(parcel, 2, ayVar == null ? null : ayVar.a);
        a1f.a(parcel, 3, this.b);
        lec lecVar = this.c;
        a1f.l(parcel, 4, lecVar == null ? null : lecVar.a);
        zf9 b = b();
        a1f.l(parcel, 5, b != null ? b.a : null);
        a1f.s(parcel, r);
    }
}
