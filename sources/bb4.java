// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class bb4 extends c4 {
    public static final Parcelable.Creator<bb4> CREATOR = new ukd(18);
    public final String a;
    public final int b;
    public final long c;
    public final boolean d;

    public bb4(String str, int i, long j, boolean z) {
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
        if (obj instanceof bb4) {
            bb4 bb4Var = (bb4) obj;
            if (p1f.a(this.a, bb4Var.a) && b() == bb4Var.b() && this.d == bb4Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(b()), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        up4 up4Var = new up4(this);
        up4Var.a(this.a, "name");
        up4Var.a(Long.valueOf(b()), "version");
        up4Var.a(Boolean.valueOf(this.d), "is_fully_rolled_out");
        return up4Var.toString();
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

    public bb4(String str, long j) {
        this(str, -1, j, false);
    }
}
