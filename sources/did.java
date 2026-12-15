// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class did extends c4 {
    public static final Parcelable.Creator<did> CREATOR = new igd((byte) 11);
    public final int a;
    public final sid b;

    public did(int i, sid sidVar) {
        this.a = i;
        this.b = sidVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9f.k(parcel, 2, this.b, i);
        c9f.s(parcel, r);
    }
}
