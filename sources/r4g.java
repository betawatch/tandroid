// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class r4g extends c4 {
    public static final Parcelable.Creator<r4g> CREATOR = new n1g((byte) 11);
    public final int a;
    public final boolean b;
    public final boolean c;

    public r4g(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        g6h.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        g6h.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        g6h.s(parcel, r);
    }
}
