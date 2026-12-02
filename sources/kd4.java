// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class kd4 extends c4 {
    public static final Parcelable.Creator<kd4> CREATOR = new frf((byte) 11);
    public final String a;

    public kd4(String str) {
        v2f.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kd4) {
            return this.a.equals(((kd4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return z00.k(new StringBuilder("FidoAppIdExtension{appid='"), this.a, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.s(parcel, r);
    }
}
