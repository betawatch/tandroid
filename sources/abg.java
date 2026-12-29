// default package

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class abg extends c4 {
    public static final Parcelable.Creator<abg> CREATOR = new img((byte) 4);
    public final PointF[] a;
    public final int b;

    public abg(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.o(parcel, 2, this.a, i);
        n0i.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        n0i.s(parcel, r);
    }
}
