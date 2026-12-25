// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class oh0 extends c4 {
    public static final Parcelable.Creator<oh0> CREATOR = new w8f((byte) 9);
    public double a;
    public double b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        double d = this.a;
        nlf.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        nlf.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        nlf.s(parcel, r);
    }
}
