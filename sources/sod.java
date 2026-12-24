// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class sod extends c4 {
    public static final Parcelable.Creator<sod> CREATOR = new ynd((byte) 11);
    public final long a;

    public sod(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof sod) && this.a == ((sod) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        ucf.s(parcel, r);
    }
}
