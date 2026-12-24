// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class cg0 extends c4 {
    public static final Parcelable.Creator<cg0> CREATOR = new t0f((byte) 9);
    public double a;
    public double b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        double d = this.a;
        ucf.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        ucf.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        ucf.s(parcel, r);
    }
}
