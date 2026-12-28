// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class jn7 extends c4 {
    public static final Parcelable.Creator<jn7> CREATOR = new r37((byte) 29);
    public final boolean a;
    public final int b;

    public jn7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        wwh.s(parcel, r);
    }
}
