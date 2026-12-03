// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class rf0 extends c4 {
    public static final Parcelable.Creator<rf0> CREATOR = new yse((byte) 9);
    public double a;
    public double b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        double d = this.a;
        v4f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        v4f.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        v4f.s(parcel, r);
    }
}
