// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class tbg extends c4 {
    public static final Parcelable.Creator<tbg> CREATOR = new zag((byte) 11);
    public final long a;

    public tbg(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof tbg) && this.a == ((tbg) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        n0i.s(parcel, r);
    }
}
