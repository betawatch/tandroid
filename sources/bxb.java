// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class bxb extends c4 {
    public static final Parcelable.Creator<bxb> CREATOR = new lhd(9);
    public final zwb a;
    public final String b;

    static {
        new bxb("supported", null);
        new bxb("not-supported", null);
    }

    public bxb(String str, String str2) {
        hze.h(str);
        try {
            this.a = zwb.a(str);
            this.b = str2;
        } catch (axb e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bxb)) {
            return false;
        }
        bxb bxbVar = (bxb) obj;
        return i8f.a(this.a, bxbVar.a) && i8f.a(this.b, bxbVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a.a);
        m1f.l(parcel, 3, this.b);
        m1f.s(parcel, r);
    }
}
