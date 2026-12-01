// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qh0 extends c4 {
    public static final Parcelable.Creator<qh0> CREATOR = new kbd((byte) 21);
    public final boolean a;
    public final byte[] b;
    public final String c;

    public qh0(boolean z, byte[] bArr, String str) {
        if (z) {
            w1f.h(bArr);
            w1f.h(str);
        }
        this.a = z;
        this.b = bArr;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qh0)) {
            return false;
        }
        qh0 qh0Var = (qh0) obj;
        return this.a == qh0Var.a && Arrays.equals(this.b, qh0Var.b) && Objects.equals(this.c, qh0Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Objects.hash(Boolean.valueOf(this.a), this.c) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        x3f.c(parcel, 2, this.b);
        x3f.l(parcel, 3, this.c);
        x3f.s(parcel, r);
    }
}
