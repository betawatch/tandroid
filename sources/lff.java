// default package

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lff extends c4 {
    public static final Parcelable.Creator<lff> CREATOR = new rqf((byte) 4);
    public final PointF[] a;
    public final int b;

    public lff(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.o(parcel, 2, this.a, i);
        s4h.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        s4h.s(parcel, r);
    }
}
