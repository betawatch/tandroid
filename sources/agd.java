// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class agd extends c4 {
    public static final Parcelable.Creator<agd> CREATOR = new bed((byte) 18);
    public final String a;

    public agd(String str) {
        r0f.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof agd) {
            return this.a.equals(((agd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 1, this.a);
        u2f.s(parcel, r);
    }
}
