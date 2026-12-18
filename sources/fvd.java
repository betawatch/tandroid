// default package

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fvd extends c4 {
    public static final Parcelable.Creator<fvd> CREATOR = new k6e((byte) 4);
    public final PointF[] a;
    public final int b;

    public fvd(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.o(parcel, 2, this.a, i);
        hkf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        hkf.s(parcel, r);
    }
}
