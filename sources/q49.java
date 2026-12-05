// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class q49 extends c4 {
    public static final Parcelable.Creator<q49> CREATOR = new shd((byte) 28);
    public final t49 a;
    public final s61 b;

    public q49(String str, int i) {
        n4f.h(str);
        try {
            this.a = t49.a(str);
            try {
                this.b = s61.a(i);
            } catch (r61 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (s49 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q49)) {
            return false;
        }
        q49 q49Var = (q49) obj;
        return this.a.equals(q49Var.a) && this.b.equals(q49Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return a10.j("PublicKeyCredentialParameters{\n type=", String.valueOf(this.a), ", \n algorithm=", String.valueOf(this.b), "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        this.a.getClass();
        q6f.l(parcel, 2, "public-key");
        q6f.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        q6f.s(parcel, r);
    }
}
