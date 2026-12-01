// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class q29 extends c4 {
    public static final Parcelable.Creator<q29> CREATOR = new efd((byte) 28);
    public final t29 a;
    public final f61 b;

    public q29(String str, int i) {
        w1f.h(str);
        try {
            this.a = t29.a(str);
            try {
                this.b = f61.a(i);
            } catch (e61 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (s29 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q29)) {
            return false;
        }
        q29 q29Var = (q29) obj;
        return this.a.equals(q29Var.a) && this.b.equals(q29Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return m00.j("PublicKeyCredentialParameters{\n type=", String.valueOf(this.a), ", \n algorithm=", String.valueOf(this.b), "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        this.a.getClass();
        x3f.l(parcel, 2, "public-key");
        x3f.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        x3f.s(parcel, r);
    }
}
