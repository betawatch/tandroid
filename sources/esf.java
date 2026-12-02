// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class esf extends c4 {
    public static final Parcelable.Creator<esf> CREATOR = new ffd((byte) 7);
    public final boolean a;

    public esf(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof esf) && this.a == ((esf) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        y3f.s(parcel, r);
    }
}
