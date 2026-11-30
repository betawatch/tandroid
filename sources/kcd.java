// default package

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class kcd extends c4 {
    public static final Parcelable.Creator<kcd> CREATOR = new wnd((byte) 4);
    public final PointF[] a;
    public final int b;

    public kcd(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.o(parcel, 2, this.a, i);
        a1f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        a1f.s(parcel, r);
    }
}
