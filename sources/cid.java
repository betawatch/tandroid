// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class cid extends c4 {
    public static final Parcelable.Creator<cid> CREATOR = new dgd((byte) 18);
    public final String a;

    public cid(String str) {
        u2f.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cid) {
            return this.a.equals(((cid) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 1, this.a);
        v4f.s(parcel, r);
    }
}
