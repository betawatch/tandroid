// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nef extends c4 {
    public static final Parcelable.Creator<nef> CREATOR = new gre((byte) 4);
    public final String a;
    public final int b;
    public final int c;

    public nef(String str, int i, int i2) {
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
        if (obj != null && nef.class == obj.getClass()) {
            nef nefVar = (nef) obj;
            if (this.b == nefVar.b && this.c == nefVar.c && ((str = this.a) == (obj2 = nefVar.a) || (str != null && str.equals(obj2)))) {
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
        return y50.k(ax2.p("WebIconParcelable{", this.b, "x", this.c, " - "), this.a, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 1, this.a);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        umf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        umf.s(parcel, r);
    }
}
