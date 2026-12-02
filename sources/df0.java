// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class df0 extends c4 {
    public static final Parcelable.Creator<df0> CREATOR = new ase((byte) 9);
    public double a;
    public double b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        double d = this.a;
        y3f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        y3f.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        y3f.s(parcel, r);
    }
}
