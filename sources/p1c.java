// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class p1c extends c4 {
    public static final Parcelable.Creator<p1c> CREATOR = new xwe(23);
    public long a;
    public long b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        long j = this.a;
        c9f.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        c9f.q(parcel, 3, 8);
        parcel.writeLong(j2);
        c9f.s(parcel, r);
    }
}
