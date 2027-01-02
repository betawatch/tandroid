// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class nz8 extends e4 {
    public static final Parcelable.Creator<nz8> CREATOR = new jig((byte) 28);
    public final qz8 a;
    public final v61 b;

    public nz8(String str, int i) {
        c7i.h(str);
        try {
            this.a = qz8.a(str);
            try {
                this.b = v61.a(i);
            } catch (u61 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (pz8 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nz8)) {
            return false;
        }
        nz8 nz8Var = (nz8) obj;
        return this.a.equals(nz8Var.a) && this.b.equals(nz8Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return b50.j("PublicKeyCredentialParameters{\n type=", String.valueOf(this.a), ", \n algorithm=", String.valueOf(this.b), "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        this.a.getClass();
        c9i.l(parcel, 2, "public-key");
        c9i.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        c9i.s(parcel, r);
    }
}
