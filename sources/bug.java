// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class bug extends e4 {
    public static final Parcelable.Creator<bug> CREATOR = new qtg((byte) 18);
    public final boolean a;
    public final long b;
    public final long c;

    public bug(long j, long j2, boolean z) {
        this.a = z;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bug) {
            bug bugVar = (bug) obj;
            if (this.a == bugVar.a && this.b == bugVar.b && this.c == bugVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CollectForDebugParcelable[skipPersistentStorage: ");
        sb.append(this.a);
        sb.append(",collectForDebugStartTimeMillis: ");
        sb.append(this.b);
        sb.append(",collectForDebugExpiryTimeMillis: ");
        return tm6.s(sb, this.c, "]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        c9i.q(parcel, 2, 8);
        parcel.writeLong(this.c);
        c9i.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        c9i.s(parcel, r);
    }
}
