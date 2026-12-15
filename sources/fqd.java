// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fqd extends c4 {
    public static final Parcelable.Creator<fqd> CREATOR = new hpd((byte) 7);
    public final String a;

    public fqd(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fqd) {
            return l6f.a(this.a, ((fqd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 1, this.a);
        q9f.s(parcel, r);
    }
}
