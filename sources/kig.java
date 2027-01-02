// default package

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kig extends e4 {
    public static final Parcelable.Creator<kig> CREATOR = new qtg((byte) 4);
    public final PointF[] a;
    public final int b;

    public kig(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.o(parcel, 2, this.a, i);
        c9i.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        c9i.s(parcel, r);
    }
}
