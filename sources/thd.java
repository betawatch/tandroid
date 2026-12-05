// default package

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class thd extends c4 {
    public static final Parcelable.Creator<thd> CREATOR = new htd((byte) 4);
    public final PointF[] a;
    public final int b;

    public thd(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.o(parcel, 2, this.a, i);
        q6f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        q6f.s(parcel, r);
    }
}
