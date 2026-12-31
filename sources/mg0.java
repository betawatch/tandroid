// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mg0 extends e4 {
    public static final Parcelable.Creator<mg0> CREATOR = new avh((byte) 9);
    public double a;
    public double b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        double d = this.a;
        o8i.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        o8i.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        o8i.s(parcel, r);
    }
}
