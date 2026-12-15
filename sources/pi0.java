// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class pi0 extends c4 {
    public static final Parcelable.Creator<pi0> CREATOR = new vgd((byte) 21);
    public final boolean a;
    public final byte[] b;
    public final String c;

    public pi0(boolean z, byte[] bArr, String str) {
        if (z) {
            n7f.h(bArr);
            n7f.h(str);
        }
        this.a = z;
        this.b = bArr;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pi0)) {
            return false;
        }
        pi0 pi0Var = (pi0) obj;
        return this.a == pi0Var.a && Arrays.equals(this.b, pi0Var.b) && Objects.equals(this.c, pi0Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Objects.hash(Boolean.valueOf(this.a), this.c) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        q9f.c(parcel, 2, this.b);
        q9f.l(parcel, 3, this.c);
        q9f.s(parcel, r);
    }
}
