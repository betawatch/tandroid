// default package

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class gfd extends c4 {
    public static final Parcelable.Creator<gfd> CREATOR = new sqd((byte) 4);
    public final PointF[] a;
    public final int b;

    public gfd(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.o(parcel, 2, this.a, i);
        y3f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        y3f.s(parcel, r);
    }
}
