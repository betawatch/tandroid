// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class gzb extends c4 {
    public static final Parcelable.Creator<gzb> CREATOR = new vjd((byte) 9);
    public final ezb a;
    public final String b;

    static {
        new gzb("supported", null);
        new gzb("not-supported", null);
    }

    public gzb(String str, String str2) {
        x1f.h(str);
        try {
            this.a = ezb.a(str);
            this.b = str2;
        } catch (fzb e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gzb)) {
            return false;
        }
        gzb gzbVar = (gzb) obj;
        return vaf.a(this.a, gzbVar.a) && vaf.a(this.b, gzbVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a.a);
        y3f.l(parcel, 3, this.b);
        y3f.s(parcel, r);
    }
}
