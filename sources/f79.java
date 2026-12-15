// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class f79 extends c4 {
    public static final Parcelable.Creator<f79> CREATOR = new qkd(28);
    public final i79 a;
    public final f71 b;

    public f79(String str, int i) {
        n7f.h(str);
        try {
            this.a = i79.a(str);
            try {
                this.b = f71.a(i);
            } catch (e71 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (h79 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f79)) {
            return false;
        }
        f79 f79Var = (f79) obj;
        return this.a.equals(f79Var.a) && this.b.equals(f79Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return o40.k("PublicKeyCredentialParameters{\n type=", String.valueOf(this.a), ", \n algorithm=", String.valueOf(this.b), "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        this.a.getClass();
        q9f.l(parcel, 2, "public-key");
        q9f.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        q9f.s(parcel, r);
    }
}
