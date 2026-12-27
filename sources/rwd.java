// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rwd extends c4 {
    public static final Parcelable.Creator<rwd> CREATOR = new vjf(9);
    public final pwd a;
    public final String b;

    static {
        new rwd("supported", null);
        new rwd("not-supported", null);
    }

    public rwd(String str, String str2) {
        t2h.h(str);
        try {
            this.a = pwd.a(str);
            this.b = str2;
        } catch (qwd e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rwd)) {
            return false;
        }
        rwd rwdVar = (rwd) obj;
        return qbh.a(this.a, rwdVar.a) && qbh.a(this.b, rwdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.l(parcel, 2, this.a.a);
        s4h.l(parcel, 3, this.b);
        s4h.s(parcel, r);
    }
}
