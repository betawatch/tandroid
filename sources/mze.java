// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class mze extends c4 {
    public static final Parcelable.Creator<mze> CREATOR = new fce((byte) 4);
    public final String a;
    public final int b;
    public final int c;

    public mze(String str, int i, int i2) {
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
        if (obj != null && mze.class == obj.getClass()) {
            mze mzeVar = (mze) obj;
            if (this.b == mzeVar.b && this.c == mzeVar.c && ((str = this.a) == (obj2 = mzeVar.a) || (str != null && str.equals(obj2)))) {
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
        return j10.k(ku2.o("WebIconParcelable{", this.b, "x", this.c, " - "), this.a, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 1, this.a);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        i7f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        i7f.s(parcel, r);
    }
}
