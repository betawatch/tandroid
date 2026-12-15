// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ild extends c4 {
    public static final Parcelable.Creator<ild> CREATOR = new okd((byte) 11);
    public final long a;

    public ild(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ild) && this.a == ((ild) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        o9f.s(parcel, r);
    }
}
