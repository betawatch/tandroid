// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ued extends c4 {
    public static final Parcelable.Creator<ued> CREATOR = new vcd((byte) 18);
    public final String a;

    public ued(String str) {
        hze.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ued) {
            return this.a.equals(((ued) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 1, this.a);
        m1f.s(parcel, r);
    }
}
