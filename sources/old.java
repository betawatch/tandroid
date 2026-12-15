// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class old extends c4 {
    public static final Parcelable.Creator<old> CREATOR = new mkd(12);
    public final int a;
    public final int b;
    public final long c;
    public final long d;

    public old(int i, int i2, long j, long j2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof old) {
            old oldVar = (old) obj;
            if (this.a == oldVar.a && this.b == oldVar.b && this.c == oldVar.c && this.d == oldVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Long.valueOf(this.d), Long.valueOf(this.c)});
    }

    public final String toString() {
        StringBuilder n = zu2.n("NetworkLocationStatus: Wifi status: ", this.a, " Cell status: ", this.b, " elapsed time NS: ");
        n.append(this.d);
        n.append(" system time ms: ");
        n.append(this.c);
        return n.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        m9f.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        m9f.q(parcel, 4, 8);
        parcel.writeLong(this.d);
        m9f.s(parcel, r);
    }
}
