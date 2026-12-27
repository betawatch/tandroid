// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lh0 extends c4 {
    public static final Parcelable.Creator<lh0> CREATOR = new wrg((byte) 9);
    public double a;
    public double b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        double d = this.a;
        s4h.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        s4h.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        s4h.s(parcel, r);
    }
}
