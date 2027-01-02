// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class su6 extends e4 {
    public final long a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public static final dg6 e = new dg6("MediaLiveSeekableRange", null);
    public static final Parcelable.Creator<su6> CREATOR = new qtg((byte) 1);

    public su6(long j, long j2, boolean z, boolean z2) {
        this.a = Math.max(j, 0L);
        this.b = Math.max(j2, 0L);
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof su6)) {
            return false;
        }
        su6 su6Var = (su6) obj;
        return this.a == su6Var.a && this.b == su6Var.b && this.c == su6Var.c && this.d == su6Var.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        c9i.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        c9i.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        c9i.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        c9i.s(parcel, r);
    }
}
