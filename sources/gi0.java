// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class gi0 extends c4 {
    public static final Parcelable.Creator<gi0> CREATOR = new b9d((byte) 21);
    public final boolean a;
    public final byte[] b;
    public final String c;

    public gi0(boolean z, byte[] bArr, String str) {
        if (z) {
            hze.h(bArr);
            hze.h(str);
        }
        this.a = z;
        this.b = bArr;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gi0)) {
            return false;
        }
        gi0 gi0Var = (gi0) obj;
        return this.a == gi0Var.a && Arrays.equals(this.b, gi0Var.b) && Objects.equals(this.c, gi0Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Objects.hash(Boolean.valueOf(this.a), this.c) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        m1f.c(parcel, 2, this.b);
        m1f.l(parcel, 3, this.c);
        m1f.s(parcel, r);
    }
}
