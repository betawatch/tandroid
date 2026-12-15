// default package

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class rkd extends c4 {
    public static final Parcelable.Creator<rkd> CREATOR = new dwd((byte) 4);
    public final PointF[] a;
    public final int b;

    public rkd(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.o(parcel, 2, this.a, i);
        q9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        q9f.s(parcel, r);
    }
}
