// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class sg0 extends c4 {
    public static final Parcelable.Creator<sg0> CREATOR = new mnh((byte) 9);
    public double a;
    public double b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        double d = this.a;
        n0i.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        n0i.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        n0i.s(parcel, r);
    }
}
