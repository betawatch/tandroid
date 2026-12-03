// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class h39 extends c4 {
    public static final Parcelable.Creator<h39> CREATOR = new dgd((byte) 28);
    public final k39 a;
    public final r61 b;

    public h39(String str, int i) {
        u2f.h(str);
        try {
            this.a = k39.a(str);
            try {
                this.b = r61.a(i);
            } catch (q61 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (j39 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h39)) {
            return false;
        }
        h39 h39Var = (h39) obj;
        return this.a.equals(h39Var.a) && this.b.equals(h39Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return z00.j("PublicKeyCredentialParameters{\n type=", String.valueOf(this.a), ", \n algorithm=", String.valueOf(this.b), "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        this.a.getClass();
        v4f.l(parcel, 2, "public-key");
        v4f.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        v4f.s(parcel, r);
    }
}
