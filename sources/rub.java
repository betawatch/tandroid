// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class rub extends c4 {
    public static final Parcelable.Creator<rub> CREATOR = new rpe(23);
    public long a;
    public long b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        long j = this.a;
        m1f.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        m1f.q(parcel, 3, 8);
        parcel.writeLong(j2);
        m1f.s(parcel, r);
    }
}
