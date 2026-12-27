// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class lh0 extends c4 {
    public static final Parcelable.Creator<lh0> CREATOR = new ltg((byte) 9);
    public double a;
    public double b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        double d = this.a;
        g6h.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        g6h.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        g6h.s(parcel, r);
    }
}
