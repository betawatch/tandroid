// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class b3e extends c4 {
    public static final Parcelable.Creator<b3e> CREATOR = new d2e((byte) 7);
    public final String a;

    public b3e(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b3e) {
            return tjf.a(this.a, ((b3e) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 1, this.a);
        umf.s(parcel, r);
    }
}
