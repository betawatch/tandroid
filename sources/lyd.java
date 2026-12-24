// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class lyd extends c4 {
    public static final Parcelable.Creator<lyd> CREATOR = new sxd((byte) 11);
    public final long a;

    public lyd(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof lyd) && this.a == ((lyd) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        umf.s(parcel, r);
    }
}
