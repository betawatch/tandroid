// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hg4 extends c4 {
    public static final Parcelable.Creator<hg4> CREATOR = new vjf(18);
    public final String a;
    public final int b;
    public final long c;
    public final boolean d;

    public hg4(String str, int i, long j, boolean z) {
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
        if (obj instanceof hg4) {
            hg4 hg4Var = (hg4) obj;
            if (m1h.a(this.a, hg4Var.a) && b() == hg4Var.b() && this.d == hg4Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(b()), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        ts4 ts4Var = new ts4(this);
        ts4Var.d(this.a, "name");
        ts4Var.d(Long.valueOf(b()), "version");
        ts4Var.d(Boolean.valueOf(this.d), "is_fully_rolled_out");
        return ts4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.l(parcel, 1, this.a);
        s4h.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        long b = b();
        s4h.q(parcel, 3, 8);
        parcel.writeLong(b);
        s4h.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        s4h.s(parcel, r);
    }

    public hg4(String str, long j) {
        this(str, -1, j, false);
    }
}
