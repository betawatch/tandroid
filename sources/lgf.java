// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lgf extends c4 {
    public static final Parcelable.Creator<lgf> CREATOR = new kff(12);
    public final int a;
    public final int b;
    public final long c;
    public final long d;

    public lgf(int i, int i2, long j, long j2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lgf) {
            lgf lgfVar = (lgf) obj;
            if (this.a == lgfVar.a && this.b == lgfVar.b && this.c == lgfVar.c && this.d == lgfVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Long.valueOf(this.d), Long.valueOf(this.c)});
    }

    public final String toString() {
        StringBuilder p = rw2.p("NetworkLocationStatus: Wifi status: ", this.a, " Cell status: ", this.b, " elapsed time NS: ");
        p.append(this.d);
        p.append(" system time ms: ");
        p.append(this.c);
        return p.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        s4h.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        s4h.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        s4h.q(parcel, 4, 8);
        parcel.writeLong(this.d);
        s4h.s(parcel, r);
    }
}
