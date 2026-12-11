// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class flc extends c4 {
    public static final Parcelable.Creator<flc> CREATOR = new bnd((byte) 23);
    public final int a;
    public final short b;
    public final short c;

    public flc(int i, short s, short s2) {
        this.a = i;
        this.b = s;
        this.c = s2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof flc)) {
            return false;
        }
        flc flcVar = (flc) obj;
        return this.a == flcVar.a && this.b == flcVar.b && this.c == flcVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Short.valueOf(this.b), Short.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        i7f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        i7f.s(parcel, r);
    }
}
