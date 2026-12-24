// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class oe4 extends c4 {
    public static final Parcelable.Creator<oe4> CREATOR = new zyf((byte) 11);
    public final String a;

    public oe4(String str) {
        saf.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof oe4) {
            return this.a.equals(((oe4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return o40.l(new StringBuilder("FidoAppIdExtension{appid='"), this.a, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 2, this.a);
        vcf.s(parcel, r);
    }
}
