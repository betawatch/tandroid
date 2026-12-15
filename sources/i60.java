// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class i60 extends c4 {
    public static final Parcelable.Creator<i60> CREATOR = new k5e((byte) 13);
    public final boolean a;

    public i60(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof i60) && this.a == ((i60) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        o9f.s(parcel, r);
    }
}
