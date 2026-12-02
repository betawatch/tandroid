// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
