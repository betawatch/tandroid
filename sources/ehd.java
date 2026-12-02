// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
