// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class me9 extends c4 {
    public static final Parcelable.Creator<me9> CREATOR = new kff((byte) 28);
    public final pe9 a;
    public final p81 b;

    public me9(String str, int i) {
        t2h.h(str);
        try {
            this.a = pe9.a(str);
            try {
                this.b = p81.a(i);
            } catch (o81 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (oe9 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof me9)) {
            return false;
        }
        me9 me9Var = (me9) obj;
        return this.a.equals(me9Var.a) && this.b.equals(me9Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return w50.j("PublicKeyCredentialParameters{\n type=", String.valueOf(this.a), ", \n algorithm=", String.valueOf(this.b), "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        this.a.getClass();
        s4h.l(parcel, 2, "public-key");
        s4h.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        s4h.s(parcel, r);
    }
}
