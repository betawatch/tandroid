// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class n60 extends c4 {
    public static final Parcelable.Creator<n60> CREATOR = new uff(2);
    public final lz a;
    public final Boolean b;
    public final cmc c;
    public final km9 d;

    public n60(String str, Boolean bool, String str2, String str3) {
        lz a;
        if (str == null) {
            a = null;
        } else {
            try {
                a = lz.a(str);
            } catch (asd | jm9 | kz e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        this.c = str2 == null ? null : cmc.a(str2);
        this.d = str3 != null ? km9.a(str3) : null;
    }

    public final km9 b() {
        km9 km9Var = this.d;
        if (km9Var == null) {
            km9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    return km9.b;
                }
                return null;
            }
        }
        return km9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n60)) {
            return false;
        }
        n60 n60Var = (n60) obj;
        return j6f.a(this.a, n60Var.a) && j6f.a(this.b, n60Var.b) && j6f.a(this.c, n60Var.c) && j6f.a(b(), n60Var.b());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, b()});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d);
        StringBuilder p = dt8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return o40.l(p, valueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        lz lzVar = this.a;
        o9f.l(parcel, 2, lzVar == null ? null : lzVar.a);
        o9f.a(parcel, 3, this.b);
        cmc cmcVar = this.c;
        o9f.l(parcel, 4, cmcVar == null ? null : cmcVar.a);
        km9 b = b();
        o9f.l(parcel, 5, b != null ? b.a : null);
        o9f.s(parcel, r);
    }
}
