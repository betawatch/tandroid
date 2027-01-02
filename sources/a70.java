// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class a70 extends e4 {
    public static final Parcelable.Creator<a70> CREATOR = new edi(2);
    public final wz a;
    public final Boolean b;
    public final rif c;
    public final be9 d;

    public a70(String str, Boolean bool, String str2, String str3) {
        wz a;
        if (str == null) {
            a = null;
        } else {
            try {
                a = wz.a(str);
            } catch (ae9 | qpg | vz e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        this.c = str2 == null ? null : rif.a(str2);
        this.d = str3 != null ? be9.a(str3) : null;
    }

    public final be9 b() {
        be9 be9Var = this.d;
        if (be9Var == null) {
            be9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    return be9.b;
                }
                return null;
            }
        }
        return be9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a70)) {
            return false;
        }
        a70 a70Var = (a70) obj;
        return y5i.a(this.a, a70Var.a) && y5i.a(this.b, a70Var.b) && y5i.a(this.c, a70Var.c) && y5i.a(b(), a70Var.b());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, b()});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d);
        StringBuilder p = qm8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return b50.k(p, valueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        wz wzVar = this.a;
        c9i.l(parcel, 2, wzVar == null ? null : wzVar.a);
        c9i.a(parcel, 3, this.b);
        rif rifVar = this.c;
        c9i.l(parcel, 4, rifVar == null ? null : rifVar.a);
        be9 b = b();
        c9i.l(parcel, 5, b != null ? b.a : null);
        c9i.s(parcel, r);
    }
}
