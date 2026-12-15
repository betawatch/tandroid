// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class cg0 extends c4 {
    public static final Parcelable.Creator<cg0> CREATOR = new lxe((byte) 9);
    public double a;
    public double b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        double d = this.a;
        q9f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        q9f.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        q9f.s(parcel, r);
    }
}
