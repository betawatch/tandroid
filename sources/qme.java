// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qme extends c4 {
    public static final Parcelable.Creator<qme> CREATOR = new sjh(23);
    public long a;
    public long b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        long j = this.a;
        wwh.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        wwh.q(parcel, 3, 8);
        parcel.writeLong(j2);
        wwh.s(parcel, r);
    }
}
