// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class nmd extends c4 {
    public static final Parcelable.Creator<nmd> CREATOR = new okd((byte) 18);
    public final String a;

    public nmd(String str) {
        l7f.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nmd) {
            return this.a.equals(((nmd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 1, this.a);
        o9f.s(parcel, r);
    }
}
