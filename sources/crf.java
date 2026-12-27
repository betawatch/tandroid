// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class crf extends c4 {
    public static final Parcelable.Creator<crf> CREATOR = new rqf((byte) 18);
    public final boolean a;
    public final long b;
    public final long c;

    public crf(long j, long j2, boolean z) {
        this.a = z;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof crf) {
            crf crfVar = (crf) obj;
            if (this.a == crfVar.a && this.b == crfVar.b && this.c == crfVar.c) {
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
        return cz6.q(sb, this.c, "]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        s4h.q(parcel, 2, 8);
        parcel.writeLong(this.c);
        s4h.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        s4h.s(parcel, r);
    }
}
