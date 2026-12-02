// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class lw6 extends c4 {
    public final long a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public static final oh6 e = new oh6("MediaLiveSeekableRange", null);
    public static final Parcelable.Creator<lw6> CREATOR = new sqd((byte) 1);

    public lw6(long j, long j2, boolean z, boolean z2) {
        this.a = Math.max(j, 0L);
        this.b = Math.max(j2, 0L);
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lw6)) {
            return false;
        }
        lw6 lw6Var = (lw6) obj;
        return this.a == lw6Var.a && this.b == lw6Var.b && this.c == lw6Var.c && this.d == lw6Var.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        y3f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        y3f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        y3f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        y3f.s(parcel, r);
    }
}
