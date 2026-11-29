// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ub4 extends c4 {
    public static final Parcelable.Creator<ub4> CREATOR = new wnf((byte) 11);
    public final String a;

    public ub4(String str) {
        hze.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ub4) {
            return this.a.equals(((ub4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return b10.k(new StringBuilder("FidoAppIdExtension{appid='"), this.a, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a);
        m1f.s(parcel, r);
    }
}
