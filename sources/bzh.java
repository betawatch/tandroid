// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bzh extends e4 {
    public static final Parcelable.Creator<bzh> CREATOR = new vbh((byte) 4);
    public final String a;
    public final int b;
    public final int c;

    public bzh(String str, int i, int i2) {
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
        if (obj != null && bzh.class == obj.getClass()) {
            bzh bzhVar = (bzh) obj;
            if (this.b == bzhVar.b && this.c == bzhVar.c && ((str = this.a) == (obj2 = bzhVar.a) || (str != null && str.equals(obj2)))) {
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
        return b50.k(sr2.p("WebIconParcelable{", this.b, "x", this.c, " - "), this.a, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 1, this.a);
        c9i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        c9i.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        c9i.s(parcel, r);
    }
}
