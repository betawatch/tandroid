// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class aj4 extends c4 {
    public static final Parcelable.Creator<aj4> CREATOR = new bqh((byte) 11);
    public final String a;

    public aj4(String str) {
        t2h.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof aj4) {
            return this.a.equals(((aj4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return w50.k(new StringBuilder("FidoAppIdExtension{appid='"), this.a, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.l(parcel, 2, this.a);
        s4h.s(parcel, r);
    }
}
