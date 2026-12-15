// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class cg0 extends c4 {
    public static final Parcelable.Creator<cg0> CREATOR = new xwe((byte) 9);
    public double a;
    public double b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        double d = this.a;
        c9f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        c9f.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        c9f.s(parcel, r);
    }
}
