// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class gh0 extends c4 {
    public static final Parcelable.Creator<gh0> CREATOR = new had((byte) 21);
    public final boolean a;
    public final byte[] b;
    public final String c;

    public gh0(boolean z, byte[] bArr, String str) {
        if (z) {
            r0f.h(bArr);
            r0f.h(str);
        }
        this.a = z;
        this.b = bArr;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gh0)) {
            return false;
        }
        gh0 gh0Var = (gh0) obj;
        return this.a == gh0Var.a && Arrays.equals(this.b, gh0Var.b) && Objects.equals(this.c, gh0Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Objects.hash(Boolean.valueOf(this.a), this.c) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        u2f.c(parcel, 2, this.b);
        u2f.l(parcel, 3, this.c);
        u2f.s(parcel, r);
    }
}
