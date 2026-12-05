// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class c60 extends c4 {
    public static final Parcelable.Creator<c60> CREATOR = new zcf(2);
    public final bz a;
    public final Boolean b;
    public final kjc c;
    public final gk9 d;

    public c60(String str, Boolean bool, String str2, String str3) {
        bz a;
        if (str == null) {
            a = null;
        } else {
            try {
                a = bz.a(str);
            } catch (az | fk9 | fpd e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        this.c = str2 == null ? null : kjc.a(str2);
        this.d = str3 != null ? gk9.a(str3) : null;
    }

    public final gk9 b() {
        gk9 gk9Var = this.d;
        if (gk9Var == null) {
            gk9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    return gk9.b;
                }
                return null;
            }
        }
        return gk9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c60)) {
            return false;
        }
        c60 c60Var = (c60) obj;
        return k3f.a(this.a, c60Var.a) && k3f.a(this.b, c60Var.b) && k3f.a(this.c, c60Var.c) && k3f.a(b(), c60Var.b());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, b()});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d);
        StringBuilder p = xq8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return a10.k(p, valueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        bz bzVar = this.a;
        q6f.l(parcel, 2, bzVar == null ? null : bzVar.a);
        q6f.a(parcel, 3, this.b);
        kjc kjcVar = this.c;
        q6f.l(parcel, 4, kjcVar == null ? null : kjcVar.a);
        gk9 b = b();
        q6f.l(parcel, 5, b != null ? b.a : null);
        q6f.s(parcel, r);
    }
}
