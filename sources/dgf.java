// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class dgf extends c4 {
    public static final Parcelable.Creator<dgf> CREATOR = new kff((byte) 11);
    public final long a;

    public dgf(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof dgf) && this.a == ((dgf) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        s4h.s(parcel, r);
    }
}
