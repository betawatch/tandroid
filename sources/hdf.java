// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hdf extends c4 {
    public static final Parcelable.Creator<hdf> CREATOR = new mbf((byte) 11);
    public final int a;
    public final wdf b;

    public hdf(int i, wdf wdfVar) {
        this.a = i;
        this.b = wdfVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        s4h.k(parcel, 2, this.b, i);
        s4h.s(parcel, r);
    }
}
