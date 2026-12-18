// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class n0e extends c4 {
    public static final Parcelable.Creator<n0e> CREATOR = new pzd((byte) 7);
    public final String a;

    public n0e(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n0e) {
            return ghf.a(this.a, ((n0e) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 1, this.a);
        hkf.s(parcel, r);
    }
}
