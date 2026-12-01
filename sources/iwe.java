// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class iwe extends c4 {
    public static final Parcelable.Creator<iwe> CREATOR = new z8e((byte) 4);
    public final String a;
    public final int b;
    public final int c;

    public iwe(String str, int i, int i2) {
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
        if (obj != null && iwe.class == obj.getClass()) {
            iwe iweVar = (iwe) obj;
            if (this.b == iweVar.b && this.c == iweVar.c && ((str = this.a) == (obj2 = iweVar.a) || (str != null && str.equals(obj2)))) {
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
        return m00.k(et2.o("WebIconParcelable{", this.b, "x", this.c, " - "), this.a, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 1, this.a);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        x3f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        x3f.s(parcel, r);
    }
}
