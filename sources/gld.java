// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class gld extends c4 {
    public static final Parcelable.Creator<gld> CREATOR = new mkd((byte) 11);
    public final long a;

    public gld(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof gld) && this.a == ((gld) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        m9f.s(parcel, r);
    }
}
