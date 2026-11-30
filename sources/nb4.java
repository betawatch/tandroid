// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class nb4 extends c4 {
    public static final Parcelable.Creator<nb4> CREATOR = new knf((byte) 11);
    public final String a;

    public nb4(String str) {
        vye.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nb4) {
            return this.a.equals(((nb4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return b00.k(new StringBuilder("FidoAppIdExtension{appid='"), this.a, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.s(parcel, r);
    }
}
