// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class b4c extends c4 {
    public static final Parcelable.Creator<b4c> CREATOR = new tod(9);
    public final z3c a;
    public final String b;

    static {
        new b4c("supported", null);
        new b4c("not-supported", null);
    }

    public b4c(String str, String str2) {
        z6f.h(str);
        try {
            this.a = z3c.a(str);
            this.b = str2;
        } catch (a4c e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b4c)) {
            return false;
        }
        b4c b4cVar = (b4c) obj;
        return yff.a(this.a, b4cVar.a) && yff.a(this.b, b4cVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a.a);
        c9f.l(parcel, 3, this.b);
        c9f.s(parcel, r);
    }
}
