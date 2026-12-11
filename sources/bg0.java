// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class bg0 extends c4 {
    public static final Parcelable.Creator<bg0> CREATOR = new eve((byte) 9);
    public double a;
    public double b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        double d = this.a;
        i7f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        i7f.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        i7f.s(parcel, r);
    }
}
