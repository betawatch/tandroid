// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class c79 extends c4 {
    public static final Parcelable.Creator<c79> CREATOR = new mkd(28);
    public final f79 a;
    public final f71 b;

    public c79(String str, int i) {
        j7f.h(str);
        try {
            this.a = f79.a(str);
            try {
                this.b = f71.a(i);
            } catch (e71 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (e79 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c79)) {
            return false;
        }
        c79 c79Var = (c79) obj;
        return this.a.equals(c79Var.a) && this.b.equals(c79Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return o40.k("PublicKeyCredentialParameters{\n type=", String.valueOf(this.a), ", \n algorithm=", String.valueOf(this.b), "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        this.a.getClass();
        m9f.l(parcel, 2, "public-key");
        m9f.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        m9f.s(parcel, r);
    }
}
