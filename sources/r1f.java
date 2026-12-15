// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class r1f extends c4 {
    public static final Parcelable.Creator<r1f> CREATOR = new jee((byte) 4);
    public final String a;
    public final int b;
    public final int c;

    public r1f(String str, int i, int i2) {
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
        if (obj != null && r1f.class == obj.getClass()) {
            r1f r1fVar = (r1f) obj;
            if (this.b == r1fVar.b && this.c == r1fVar.c && ((str = this.a) == (obj2 = r1fVar.a) || (str != null && str.equals(obj2)))) {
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
        return o40.l(zu2.n("WebIconParcelable{", this.b, "x", this.c, " - "), this.a, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 1, this.a);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        o9f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        o9f.s(parcel, r);
    }
}
