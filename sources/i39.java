// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class i39 extends c4 {
    public static final Parcelable.Creator<i39> CREATOR = new egd((byte) 28);
    public final l39 a;
    public final r61 b;

    public i39(String str, int i) {
        v2f.h(str);
        try {
            this.a = l39.a(str);
            try {
                this.b = r61.a(i);
            } catch (q61 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (k39 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i39)) {
            return false;
        }
        i39 i39Var = (i39) obj;
        return this.a.equals(i39Var.a) && this.b.equals(i39Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return z00.j("PublicKeyCredentialParameters{\n type=", String.valueOf(this.a), ", \n algorithm=", String.valueOf(this.b), "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        this.a.getClass();
        w4f.l(parcel, 2, "public-key");
        w4f.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        w4f.s(parcel, r);
    }
}
