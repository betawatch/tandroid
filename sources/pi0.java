// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class pi0 extends c4 {
    public static final Parcelable.Creator<pi0> CREATOR = new rgd((byte) 21);
    public final boolean a;
    public final byte[] b;
    public final String c;

    public pi0(boolean z, byte[] bArr, String str) {
        if (z) {
            j7f.h(bArr);
            j7f.h(str);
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
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        m9f.c(parcel, 2, this.b);
        m9f.l(parcel, 3, this.c);
        m9f.s(parcel, r);
    }
}
