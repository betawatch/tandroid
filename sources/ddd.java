// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ddd extends c4 {
    public static final Parcelable.Creator<ddd> CREATOR = new jcd((byte) 11);
    public final long a;

    public ddd(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ddd) && this.a == ((ddd) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        a1f.s(parcel, r);
    }
}
