// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class te0 extends c4 {
    public static final Parcelable.Creator<te0> CREATOR = new fpe((byte) 9);
    public double a;
    public double b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        double d = this.a;
        a1f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        a1f.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        a1f.s(parcel, r);
    }
}
