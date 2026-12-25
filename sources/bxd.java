// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bxd extends c4 {
    public static final Parcelable.Creator<bxd> CREATOR = new jwd(10);
    public double a;
    public boolean b;
    public int c;
    public xt d;
    public int e;
    public m1e f;
    public double h;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bxd)) {
            return false;
        }
        bxd bxdVar = (bxd) obj;
        if (this.a == bxdVar.a && this.b == bxdVar.b && this.c == bxdVar.c && tg1.d(this.d, bxdVar.d) && this.e == bxdVar.e) {
            m1e m1eVar = this.f;
            if (tg1.d(m1eVar, m1eVar) && this.h == bxdVar.h) {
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
        int r = nlf.r(parcel, 20293);
        double d = this.a;
        nlf.q(parcel, 2, 8);
        parcel.writeDouble(d);
        boolean z = this.b;
        nlf.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.c;
        nlf.q(parcel, 4, 4);
        parcel.writeInt(i2);
        nlf.k(parcel, 5, this.d, i);
        int i3 = this.e;
        nlf.q(parcel, 6, 4);
        parcel.writeInt(i3);
        nlf.k(parcel, 7, this.f, i);
        double d2 = this.h;
        nlf.q(parcel, 8, 8);
        parcel.writeDouble(d2);
        nlf.s(parcel, r);
    }
}
