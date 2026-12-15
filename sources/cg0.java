// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class cg0 extends c4 {
    public static final Parcelable.Creator<cg0> CREATOR = new jxe((byte) 9);
    public double a;
    public double b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        double d = this.a;
        o9f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        o9f.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        o9f.s(parcel, r);
    }
}
