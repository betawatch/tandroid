// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class f89 extends c4 {
    public static final Parcelable.Creator<f89> CREATOR = new zag((byte) 28);
    public final i89 a;
    public final n71 b;

    public f89(String str, int i) {
        ryh.h(str);
        try {
            this.a = i89.a(str);
            try {
                this.b = n71.a(i);
            } catch (m71 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (h89 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f89)) {
            return false;
        }
        f89 f89Var = (f89) obj;
        return this.a.equals(f89Var.a) && this.b.equals(f89Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return h50.j("PublicKeyCredentialParameters{\n type=", String.valueOf(this.a), ", \n algorithm=", String.valueOf(this.b), "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        this.a.getClass();
        n0i.l(parcel, 2, "public-key");
        n0i.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        n0i.s(parcel, r);
    }
}
