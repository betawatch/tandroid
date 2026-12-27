// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class a67 extends c4 {
    public final long a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public static final jr6 e = new jr6("MediaLiveSeekableRange", null);
    public static final Parcelable.Creator<a67> CREATOR = new rqf((byte) 1);

    public a67(long j, long j2, boolean z, boolean z2) {
        this.a = Math.max(j, 0L);
        this.b = Math.max(j2, 0L);
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a67)) {
            return false;
        }
        a67 a67Var = (a67) obj;
        return this.a == a67Var.a && this.b == a67Var.b && this.c == a67Var.c && this.d == a67Var.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        s4h.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        s4h.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        s4h.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        s4h.s(parcel, r);
    }
}
