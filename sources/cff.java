// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class cff extends c4 {
    public static final Parcelable.Creator<cff> CREATOR = new bdf((byte) 12);
    public final int a;
    public final nx2 b;
    public final nff c;

    public cff(int i, nx2 nx2Var, nff nffVar) {
        this.a = i;
        this.b = nx2Var;
        this.c = nffVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        g6h.k(parcel, 2, this.b, i);
        g6h.k(parcel, 3, this.c, i);
        g6h.s(parcel, r);
    }
}
