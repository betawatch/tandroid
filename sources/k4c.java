// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class k4c extends c4 {
    public static final Parcelable.Creator<k4c> CREATOR = new fpd(9);
    public final i4c a;
    public final String b;

    static {
        new k4c("supported", null);
        new k4c("not-supported", null);
    }

    public k4c(String str, String str2) {
        l7f.h(str);
        try {
            this.a = i4c.a(str);
            this.b = str2;
        } catch (j4c e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k4c)) {
            return false;
        }
        k4c k4cVar = (k4c) obj;
        return kgf.a(this.a, k4cVar.a) && kgf.a(this.b, k4cVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 2, this.a.a);
        o9f.l(parcel, 3, this.b);
        o9f.s(parcel, r);
    }
}
