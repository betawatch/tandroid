// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class e09 extends c4 {
    public static final Parcelable.Creator<e09> CREATOR = new jcd((byte) 28);
    public final h09 a;
    public final u51 b;

    public e09(String str, int i) {
        vye.h(str);
        try {
            this.a = h09.a(str);
            try {
                this.b = u51.a(i);
            } catch (t51 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (g09 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e09)) {
            return false;
        }
        e09 e09Var = (e09) obj;
        return this.a.equals(e09Var.a) && this.b.equals(e09Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return b00.j("PublicKeyCredentialParameters{\n type=", String.valueOf(this.a), ", \n algorithm=", String.valueOf(this.b), "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        this.a.getClass();
        a1f.l(parcel, 2, "public-key");
        a1f.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        a1f.s(parcel, r);
    }
}
