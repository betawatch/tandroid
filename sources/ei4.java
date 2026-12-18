// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ei4 extends c4 {
    public static final Parcelable.Creator<ei4> CREATOR = new x5g((byte) 11);
    public final String a;

    public ei4(String str) {
        mif.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ei4) {
            return this.a.equals(((ei4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return y40.k(new StringBuilder("FidoAppIdExtension{appid='"), this.a, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.s(parcel, r);
    }
}
