// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class nn7 extends c4 {
    public static final Parcelable.Creator<nn7> CREATOR = new t37((byte) 29);
    public final boolean a;
    public final int b;

    public nn7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        q9f.s(parcel, r);
    }
}
