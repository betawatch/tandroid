// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class twb extends c4 {
    public static final Parcelable.Creator<twb> CREATOR = new ase(23);
    public long a;
    public long b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        long j = this.a;
        y3f.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        y3f.q(parcel, 3, 8);
        parcel.writeLong(j2);
        y3f.s(parcel, r);
    }
}
