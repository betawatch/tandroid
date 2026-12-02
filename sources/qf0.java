// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class qf0 extends c4 {
    public static final Parcelable.Creator<qf0> CREATOR = new zse((byte) 9);
    public double a;
    public double b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        double d = this.a;
        w4f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        w4f.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        w4f.s(parcel, r);
    }
}
