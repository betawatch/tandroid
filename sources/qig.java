// default package

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qig extends e4 {
    public static final Parcelable.Creator<qig> CREATOR = new xtg((byte) 4);
    public final PointF[] a;
    public final int b;

    public qig(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.o(parcel, 2, this.a, i);
        o8i.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        o8i.s(parcel, r);
    }
}
