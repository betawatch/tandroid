// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class n60 extends c4 {
    public static final Parcelable.Creator<n60> CREATOR = new fjf(2);
    public final lz a;
    public final Boolean b;
    public final voc c;
    public final jo9 d;

    public n60(String str, Boolean bool, String str2, String str3) {
        lz a;
        if (str == null) {
            a = null;
        } else {
            try {
                a = lz.a(str);
            } catch (io9 | kvd | kz e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        this.c = str2 == null ? null : voc.a(str2);
        this.d = str3 != null ? jo9.a(str3) : null;
    }

    public final jo9 b() {
        jo9 jo9Var = this.d;
        if (jo9Var == null) {
            jo9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    return jo9.b;
                }
                return null;
            }
        }
        return jo9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n60)) {
            return false;
        }
        n60 n60Var = (n60) obj;
        return p9f.a(this.a, n60Var.a) && p9f.a(this.b, n60Var.b) && p9f.a(this.c, n60Var.c) && p9f.a(b(), n60Var.b());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, b()});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d);
        StringBuilder p = vu8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return o40.l(p, valueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        lz lzVar = this.a;
        vcf.l(parcel, 2, lzVar == null ? null : lzVar.a);
        vcf.a(parcel, 3, this.b);
        voc vocVar = this.c;
        vcf.l(parcel, 4, vocVar == null ? null : vocVar.a);
        jo9 b = b();
        vcf.l(parcel, 5, b != null ? b.a : null);
        vcf.s(parcel, r);
    }
}
