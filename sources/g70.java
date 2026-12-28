// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class g70 extends c4 {
    public static final Parcelable.Creator<g70> CREATOR = new d2i(2);
    public final b00 a;
    public final Boolean b;
    public final w6f c;
    public final ql9 d;

    public g70(String str, Boolean bool, String str2, String str3) {
        b00 a;
        if (str == null) {
            a = null;
        } else {
            try {
                a = b00.a(str);
            } catch (a00 | meg | pl9 e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        this.c = str2 == null ? null : w6f.a(str2);
        this.d = str3 != null ? ql9.a(str3) : null;
    }

    public final ql9 b() {
        ql9 ql9Var = this.d;
        if (ql9Var == null) {
            ql9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    return ql9.b;
                }
                return null;
            }
        }
        return ql9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g70)) {
            return false;
        }
        g70 g70Var = (g70) obj;
        return tth.a(this.a, g70Var.a) && tth.a(this.b, g70Var.b) && tth.a(this.c, g70Var.c) && tth.a(b(), g70Var.b());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, b()});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d);
        StringBuilder p = vs8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return h50.k(p, valueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        b00 b00Var = this.a;
        wwh.l(parcel, 2, b00Var == null ? null : b00Var.a);
        wwh.a(parcel, 3, this.b);
        w6f w6fVar = this.c;
        wwh.l(parcel, 4, w6fVar == null ? null : w6fVar.a);
        ql9 b = b();
        wwh.l(parcel, 5, b != null ? b.a : null);
        wwh.s(parcel, r);
    }
}
