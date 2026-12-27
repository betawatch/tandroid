// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ovd extends c4 {
    public static final Parcelable.Creator<ovd> CREATOR = new ltg(23);
    public long a;
    public long b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        long j = this.a;
        g6h.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        g6h.q(parcel, 3, 8);
        parcel.writeLong(j2);
        g6h.s(parcel, r);
    }
}
