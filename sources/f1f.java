// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class f1f extends c4 {
    public static final Parcelable.Creator<f1f> CREATOR = new xde((byte) 4);
    public final String a;
    public final int b;
    public final int c;

    public f1f(String str, int i, int i2) {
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
        if (obj != null && f1f.class == obj.getClass()) {
            f1f f1fVar = (f1f) obj;
            if (this.b == f1fVar.b && this.c == f1fVar.c && ((str = this.a) == (obj2 = f1fVar.a) || (str != null && str.equals(obj2)))) {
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
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 1, this.a);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        c9f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        c9f.s(parcel, r);
    }
}
