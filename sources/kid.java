// default package

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class kid extends c4 {
    public static final Parcelable.Creator<kid> CREATOR = new ytd((byte) 4);
    public final PointF[] a;
    public final int b;

    public kid(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.o(parcel, 2, this.a, i);
        i7f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        i7f.s(parcel, r);
    }
}
