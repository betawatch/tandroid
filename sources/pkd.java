// default package

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class pkd extends c4 {
    public static final Parcelable.Creator<pkd> CREATOR = new bwd((byte) 4);
    public final PointF[] a;
    public final int b;

    public pkd(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.o(parcel, 2, this.a, i);
        o9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        o9f.s(parcel, r);
    }
}
