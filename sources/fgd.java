// default package

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class fgd extends c4 {
    public static final Parcelable.Creator<fgd> CREATOR = new srd((byte) 4);
    public final PointF[] a;
    public final int b;

    public fgd(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.o(parcel, 2, this.a, i);
        w4f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        w4f.s(parcel, r);
    }
}
