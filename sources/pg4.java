// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class pg4 extends c4 {
    public static final Parcelable.Creator<pg4> CREATOR = new d2e(18);
    public final String a;
    public final int b;
    public final long c;
    public final boolean d;

    public pg4(String str, int i, long j, boolean z) {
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
        if (obj instanceof pg4) {
            pg4 pg4Var = (pg4) obj;
            if (tjf.a(this.a, pg4Var.a) && b() == pg4Var.b() && this.d == pg4Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(b()), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        ct4 ct4Var = new ct4(this);
        ct4Var.b(this.a, "name");
        ct4Var.b(Long.valueOf(b()), "version");
        ct4Var.b(Boolean.valueOf(this.d), "is_fully_rolled_out");
        return ct4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 1, this.a);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        long b = b();
        umf.q(parcel, 3, 8);
        parcel.writeLong(b);
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        umf.s(parcel, r);
    }

    public pg4(String str, long j) {
        this(str, -1, j, false);
    }
}
