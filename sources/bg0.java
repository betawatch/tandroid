// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class bg0 extends c4 {
    public static final Parcelable.Creator<bg0> CREATOR = new mve((byte) 9);
    public double a;
    public double b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        double d = this.a;
        r7f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        r7f.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        r7f.s(parcel, r);
    }
}
