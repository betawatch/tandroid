// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class mf9 extends c4 {
    public static final Parcelable.Creator<mf9> CREATOR = new zgf((byte) 28);
    public final pf9 a;
    public final q81 b;

    public mf9(String str, int i) {
        g4h.h(str);
        try {
            this.a = pf9.a(str);
            try {
                this.b = q81.a(i);
            } catch (p81 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (of9 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mf9)) {
            return false;
        }
        mf9 mf9Var = (mf9) obj;
        return this.a.equals(mf9Var.a) && this.b.equals(mf9Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return w50.j("PublicKeyCredentialParameters{\n type=", String.valueOf(this.a), ", \n algorithm=", String.valueOf(this.b), "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        this.a.getClass();
        g6h.l(parcel, 2, "public-key");
        g6h.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        g6h.s(parcel, r);
    }
}
