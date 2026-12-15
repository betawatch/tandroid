// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class n60 extends c4 {
    public static final Parcelable.Creator<n60> CREATOR = new iff(2);
    public final lz a;
    public final Boolean b;
    public final tlc c;
    public final gm9 d;

    public n60(String str, Boolean bool, String str2, String str3) {
        lz a;
        if (str == null) {
            a = null;
        } else {
            try {
                a = lz.a(str);
            } catch (fm9 | kz | ord e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        this.c = str2 == null ? null : tlc.a(str2);
        this.d = str3 != null ? gm9.a(str3) : null;
    }

    public final gm9 b() {
        gm9 gm9Var = this.d;
        if (gm9Var == null) {
            gm9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    return gm9.b;
                }
                return null;
            }
        }
        return gm9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n60)) {
            return false;
        }
        n60 n60Var = (n60) obj;
        return x5f.a(this.a, n60Var.a) && x5f.a(this.b, n60Var.b) && x5f.a(this.c, n60Var.c) && x5f.a(b(), n60Var.b());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, b()});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d);
        StringBuilder p = zs8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return o40.l(p, valueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        lz lzVar = this.a;
        c9f.l(parcel, 2, lzVar == null ? null : lzVar.a);
        c9f.a(parcel, 3, this.b);
        tlc tlcVar = this.c;
        c9f.l(parcel, 4, tlcVar == null ? null : tlcVar.a);
        gm9 b = b();
        c9f.l(parcel, 5, b != null ? b.a : null);
        c9f.s(parcel, r);
    }
}
