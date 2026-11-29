// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class da4 extends c4 {
    public static final Parcelable.Creator<da4> CREATOR = new lhd(18);
    public final String a;
    public final int b;
    public final long c;
    public final boolean d;

    public da4(String str, int i, long j, boolean z) {
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    public final long b() {
        long j = this.c;
        return j == -1 ? this.b : j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof da4) {
            da4 da4Var = (da4) obj;
            if (fye.a(this.a, da4Var.a) && b() == da4Var.b() && this.d == da4Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(b()), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        do4 do4Var = new do4(this);
        do4Var.a(this.a, "name");
        do4Var.a(Long.valueOf(b()), "version");
        do4Var.a(Boolean.valueOf(this.d), "is_fully_rolled_out");
        return do4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 1, this.a);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        long b = b();
        m1f.q(parcel, 3, 8);
        parcel.writeLong(b);
        m1f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        m1f.s(parcel, r);
    }

    public da4(String str, long j) {
        this(str, -1, j, false);
    }
}
