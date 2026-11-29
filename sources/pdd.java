// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pdd extends c4 {
    public static final Parcelable.Creator<pdd> CREATOR = new vcd((byte) 11);
    public final long a;

    public pdd(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof pdd) && this.a == ((pdd) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        m1f.s(parcel, r);
    }
}
