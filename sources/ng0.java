// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ng0 extends c4 {
    public static final Parcelable.Creator<ng0> CREATOR = new s7f((byte) 9);
    public double a;
    public double b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        double d = this.a;
        hkf.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        hkf.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        hkf.s(parcel, r);
    }
}
