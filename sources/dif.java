// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class dif extends c4 {
    public static final Parcelable.Creator<dif> CREATOR = new zgf((byte) 14);
    public final boolean a;

    public dif(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof dif) && this.a == ((dif) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        g6h.s(parcel, r);
    }
}
