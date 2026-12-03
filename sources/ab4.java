// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ab4 extends c4 {
    public static final Parcelable.Creator<ab4> CREATOR = new ukd(18);
    public final String a;
    public final int b;
    public final long c;
    public final boolean d;

    public ab4(String str, int i, long j, boolean z) {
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
        if (obj instanceof ab4) {
            ab4 ab4Var = (ab4) obj;
            if (p1f.a(this.a, ab4Var.a) && b() == ab4Var.b() && this.d == ab4Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(b()), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        sp4 sp4Var = new sp4(this);
        sp4Var.a(this.a, "name");
        sp4Var.a(Long.valueOf(b()), "version");
        sp4Var.a(Boolean.valueOf(this.d), "is_fully_rolled_out");
        return sp4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 1, this.a);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        long b = b();
        v4f.q(parcel, 3, 8);
        parcel.writeLong(b);
        v4f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        v4f.s(parcel, r);
    }

    public ab4(String str, long j) {
        this(str, -1, j, false);
    }
}
