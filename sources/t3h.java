// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class t3h extends c4 {
    public static final Parcelable.Creator<t3h> CREATOR = new ltg((byte) 5);
    public int a;
    public boolean b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        int i2 = this.a;
        g6h.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        g6h.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        g6h.s(parcel, r);
    }
}
