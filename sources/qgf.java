// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qgf extends c4 {
    public static final Parcelable.Creator<qgf> CREATOR = new kaf(11);
    public final float a;
    public final int b;

    public qgf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        x3f.s(parcel, r);
    }
}
