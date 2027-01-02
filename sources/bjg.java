// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bjg extends e4 {
    public static final Parcelable.Creator<bjg> CREATOR = new jig(10);
    public double a;
    public boolean b;
    public int c;
    public kt d;
    public int e;
    public ong f;
    public double h;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bjg)) {
            return false;
        }
        bjg bjgVar = (bjg) obj;
        if (this.a == bjgVar.a && this.b == bjgVar.b && this.c == bjgVar.c && me1.d(this.d, bjgVar.d) && this.e == bjgVar.e) {
            ong ongVar = this.f;
            if (me1.d(ongVar, ongVar) && this.h == bjgVar.h) {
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
        int r = c9i.r(parcel, 20293);
        double d = this.a;
        c9i.q(parcel, 2, 8);
        parcel.writeDouble(d);
        boolean z = this.b;
        c9i.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.c;
        c9i.q(parcel, 4, 4);
        parcel.writeInt(i2);
        c9i.k(parcel, 5, this.d, i);
        int i3 = this.e;
        c9i.q(parcel, 6, 4);
        parcel.writeInt(i3);
        c9i.k(parcel, 7, this.f, i);
        double d2 = this.h;
        c9i.q(parcel, 8, 8);
        parcel.writeDouble(d2);
        c9i.s(parcel, r);
    }
}
