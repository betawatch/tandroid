// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ggd extends c4 {
    public static final Parcelable.Creator<ggd> CREATOR = new efd(12);
    public final int a;
    public final int b;
    public final long c;
    public final long d;

    public ggd(int i, int i2, long j, long j2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ggd) {
            ggd ggdVar = (ggd) obj;
            if (this.a == ggdVar.a && this.b == ggdVar.b && this.c == ggdVar.c && this.d == ggdVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Long.valueOf(this.d), Long.valueOf(this.c)});
    }

    public final String toString() {
        StringBuilder o = et2.o("NetworkLocationStatus: Wifi status: ", this.a, " Cell status: ", this.b, " elapsed time NS: ");
        o.append(this.d);
        o.append(" system time ms: ");
        o.append(this.c);
        return o.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        x3f.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        x3f.q(parcel, 4, 8);
        parcel.writeLong(this.d);
        x3f.s(parcel, r);
    }
}
