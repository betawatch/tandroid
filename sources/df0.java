// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
