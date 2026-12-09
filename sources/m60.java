// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class m60 extends c4 {
    public static final Parcelable.Creator<m60> CREATOR = new ydf(2);
    public final mz a;
    public final Boolean b;
    public final kkc c;
    public final ll9 d;

    public m60(String str, Boolean bool, String str2, String str3) {
        mz a;
        if (str == null) {
            a = null;
        } else {
            try {
                a = mz.a(str);
            } catch (dqd | kl9 | lz e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        this.c = str2 == null ? null : kkc.a(str2);
        this.d = str3 != null ? ll9.a(str3) : null;
    }

    public final ll9 b() {
        ll9 ll9Var = this.d;
        if (ll9Var == null) {
            ll9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    return ll9.b;
                }
                return null;
            }
        }
        return ll9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m60)) {
            return false;
        }
        m60 m60Var = (m60) obj;
        return m4f.a(this.a, m60Var.a) && m4f.a(this.b, m60Var.b) && m4f.a(this.c, m60Var.c) && m4f.a(b(), m60Var.b());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, b()});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d);
        StringBuilder p = js8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return k10.k(p, valueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        mz mzVar = this.a;
        r7f.l(parcel, 2, mzVar == null ? null : mzVar.a);
        r7f.a(parcel, 3, this.b);
        kkc kkcVar = this.c;
        r7f.l(parcel, 4, kkcVar == null ? null : kkcVar.a);
        ll9 b = b();
        r7f.l(parcel, 5, b != null ? b.a : null);
        r7f.s(parcel, r);
    }
}
