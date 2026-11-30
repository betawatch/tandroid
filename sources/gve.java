// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class gve extends c4 {
    public static final Parcelable.Creator<gve> CREATOR = new w7e((byte) 4);
    public final String a;
    public final int b;
    public final int c;

    public gve(String str, int i, int i2) {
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
        if (obj != null && gve.class == obj.getClass()) {
            gve gveVar = (gve) obj;
            if (this.b == gveVar.b && this.c == gveVar.c && ((str = this.a) == (obj2 = gveVar.a) || (str != null && str.equals(obj2)))) {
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
        return b00.k(ls2.o("WebIconParcelable{", this.b, "x", this.c, " - "), this.a, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 1, this.a);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        u2f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        u2f.s(parcel, r);
    }
}
