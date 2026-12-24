// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ij4 extends c4 {
    public static final Parcelable.Creator<ij4> CREATOR = new j8g((byte) 11);
    public final String a;

    public ij4(String str) {
        zkf.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ij4) {
            return this.a.equals(((ij4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return y50.k(new StringBuilder("FidoAppIdExtension{appid='"), this.a, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 2, this.a);
        umf.s(parcel, r);
    }
}
