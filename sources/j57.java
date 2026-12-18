// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class j57 extends c4 {
    public final long a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public static final jq6 e = new jq6("MediaLiveSeekableRange", null);
    public static final Parcelable.Creator<j57> CREATOR = new k6e((byte) 1);

    public j57(long j, long j2, boolean z, boolean z2) {
        this.a = Math.max(j, 0L);
        this.b = Math.max(j2, 0L);
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j57)) {
            return false;
        }
        j57 j57Var = (j57) obj;
        return this.a == j57Var.a && this.b == j57Var.b && this.c == j57Var.c && this.d == j57Var.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        hkf.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        hkf.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        hkf.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        hkf.s(parcel, r);
    }
}
