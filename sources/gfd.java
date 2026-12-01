// default package

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
