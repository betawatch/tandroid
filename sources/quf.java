// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class quf extends c4 {
    public static final Parcelable.Creator<quf> CREATOR = new gsf((byte) 13);
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public quf(int i, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        g6h.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        g6h.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        g6h.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        g6h.s(parcel, r);
    }
}
