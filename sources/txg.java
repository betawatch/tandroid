// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class txg extends c4 {
    public static final Parcelable.Creator<txg> CREATOR = new mag((byte) 4);
    public final String a;
    public final int b;
    public final int c;

    public txg(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        Object obj2;
        String str;
        if (this == obj) {
            return true;
        }
        if (obj != null && txg.class == obj.getClass()) {
            txg txgVar = (txg) obj;
            if (this.b == txgVar.b && this.c == txgVar.c && ((str = this.a) == (obj2 = txgVar.a) || (str != null && str.equals(obj2)))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Integer.valueOf(this.b), Integer.valueOf(this.c)});
    }

    public final String toString() {
        Locale locale = Locale.US;
        return w50.k(sw2.p("WebIconParcelable{", this.b, "x", this.c, " - "), this.a, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 1, this.a);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        g6h.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        g6h.s(parcel, r);
    }
}
