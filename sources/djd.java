// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class djd extends c4 {
    public static final Parcelable.Creator<djd> CREATOR = new jid((byte) 11);
    public final long a;

    public djd(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof djd) && this.a == ((djd) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        i7f.s(parcel, r);
    }
}
