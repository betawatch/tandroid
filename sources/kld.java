// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class kld extends c4 {
    public static final Parcelable.Creator<kld> CREATOR = new qkd((byte) 11);
    public final long a;

    public kld(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof kld) && this.a == ((kld) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        q9f.s(parcel, r);
    }
}
