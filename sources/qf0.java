// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qf0 extends c4 {
    public static final Parcelable.Creator<qf0> CREATOR = new yse((byte) 9);
    public double a;
    public double b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        double d = this.a;
        v4f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        v4f.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        v4f.s(parcel, r);
    }
}
