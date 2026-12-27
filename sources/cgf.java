// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cgf extends c4 {
    public static final Parcelable.Creator<cgf> CREATOR = new kff(10);
    public double a;
    public boolean b;
    public int c;
    public vt d;
    public int e;
    public nkf f;
    public double h;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cgf)) {
            return false;
        }
        cgf cgfVar = (cgf) obj;
        if (this.a == cgfVar.a && this.b == cgfVar.b && this.c == cgfVar.c && og1.d(this.d, cgfVar.d) && this.e == cgfVar.e) {
            nkf nkfVar = this.f;
            if (og1.d(nkfVar, nkfVar) && this.h == cgfVar.h) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Double.valueOf(this.a), Boolean.valueOf(this.b), Integer.valueOf(this.c), this.d, Integer.valueOf(this.e), this.f, Double.valueOf(this.h)});
    }

    public final String toString() {
        return String.format(Locale.ROOT, "volume=%f", Double.valueOf(this.a));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        double d = this.a;
        s4h.q(parcel, 2, 8);
        parcel.writeDouble(d);
        boolean z = this.b;
        s4h.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.c;
        s4h.q(parcel, 4, 4);
        parcel.writeInt(i2);
        s4h.k(parcel, 5, this.d, i);
        int i3 = this.e;
        s4h.q(parcel, 6, 4);
        parcel.writeInt(i3);
        s4h.k(parcel, 7, this.f, i);
        double d2 = this.h;
        s4h.q(parcel, 8, 8);
        parcel.writeDouble(d2);
        s4h.s(parcel, r);
    }
}
