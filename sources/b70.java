// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class b70 extends e4 {
    public static final Parcelable.Creator<b70> CREATOR = new kdi(2);
    public final xz a;
    public final Boolean b;
    public final sif c;
    public final wh9 d;

    public b70(String str, Boolean bool, String str2, String str3) {
        xz a;
        if (str == null) {
            a = null;
        } else {
            try {
                a = xz.a(str);
            } catch (vh9 | wpg | wz e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        this.c = str2 == null ? null : sif.a(str2);
        this.d = str3 != null ? wh9.a(str3) : null;
    }

    public final wh9 b() {
        wh9 wh9Var = this.d;
        if (wh9Var == null) {
            wh9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    return wh9.b;
                }
                return null;
            }
        }
        return wh9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b70)) {
            return false;
        }
        b70 b70Var = (b70) obj;
        return t5i.a(this.a, b70Var.a) && t5i.a(this.b, b70Var.b) && t5i.a(this.c, b70Var.c) && t5i.a(b(), b70Var.b());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, b()});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d);
        StringBuilder p = qp8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return c50.k(p, valueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        xz xzVar = this.a;
        o8i.l(parcel, 2, xzVar == null ? null : xzVar.a);
        o8i.a(parcel, 3, this.b);
        sif sifVar = this.c;
        o8i.l(parcel, 4, sifVar == null ? null : sifVar.a);
        wh9 b = b();
        o8i.l(parcel, 5, b != null ? b.a : null);
        o8i.s(parcel, r);
    }
}
