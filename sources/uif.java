// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class uif extends c4 {
    public static final Parcelable.Creator<uif> CREATOR = new zgf((byte) 18);
    public final String a;

    public uif(String str) {
        g4h.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof uif) {
            return this.a.equals(((uif) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 1, this.a);
        g6h.s(parcel, r);
    }
}
