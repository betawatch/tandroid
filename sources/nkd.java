// default package

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class nkd extends c4 {
    public static final Parcelable.Creator<nkd> CREATOR = new zvd((byte) 4);
    public final PointF[] a;
    public final int b;

    public nkd(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.o(parcel, 2, this.a, i);
        m9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        m9f.s(parcel, r);
    }
}
