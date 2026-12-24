// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class epd extends c4 {
    public static final Parcelable.Creator<epd> CREATOR = new ynd((byte) 14);
    public final boolean a;

    public epd(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof epd) && this.a == ((epd) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        vcf.s(parcel, r);
    }
}
