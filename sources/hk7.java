// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class hk7 extends c4 {
    public static final Parcelable.Creator<hk7> CREATOR = new p07((byte) 29);
    public final boolean a;
    public final int b;

    public hk7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        y3f.s(parcel, r);
    }
}
