// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class oe4 extends c4 {
    public static final Parcelable.Creator<oe4> CREATOR = new dvf((byte) 11);
    public final String a;

    public oe4(String str) {
        z6f.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof oe4) {
            return this.a.equals(((oe4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return o40.l(new StringBuilder("FidoAppIdExtension{appid='"), this.a, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a);
        c9f.s(parcel, r);
    }
}
