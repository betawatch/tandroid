// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class c5f extends c4 {
    public static final Parcelable.Creator<c5f> CREATOR = new uhe((byte) 4);
    public final String a;
    public final int b;
    public final int c;

    public c5f(String str, int i, int i2) {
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
        if (obj != null && c5f.class == obj.getClass()) {
            c5f c5fVar = (c5f) obj;
            if (this.b == c5fVar.b && this.c == c5fVar.c && ((str = this.a) == (obj2 = c5fVar.a) || (str != null && str.equals(obj2)))) {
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
        return o40.l(xu2.n("WebIconParcelable{", this.b, "x", this.c, " - "), this.a, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 1, this.a);
        vcf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        vcf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        vcf.s(parcel, r);
    }
}
