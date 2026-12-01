// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class df0 extends c4 {
    public static final Parcelable.Creator<df0> CREATOR = new zre((byte) 9);
    public double a;
    public double b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        double d = this.a;
        x3f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        x3f.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        x3f.s(parcel, r);
    }
}
