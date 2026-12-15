// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class cg0 extends c4 {
    public static final Parcelable.Creator<cg0> CREATOR = new hxe((byte) 9);
    public double a;
    public double b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        double d = this.a;
        m9f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        m9f.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        m9f.s(parcel, r);
    }
}
