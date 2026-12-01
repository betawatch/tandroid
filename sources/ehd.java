// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ehd extends c4 {
    public static final Parcelable.Creator<ehd> CREATOR = new ffd((byte) 18);
    public final String a;

    public ehd(String str) {
        x1f.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ehd) {
            return this.a.equals(((ehd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 1, this.a);
        y3f.s(parcel, r);
    }
}
