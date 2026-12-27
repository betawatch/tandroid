// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class mu7 extends c4 {
    public static final Parcelable.Creator<mu7> CREATOR = new oa7((byte) 29);
    public final boolean a;
    public final int b;

    public mu7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        g6h.s(parcel, r);
    }
}
