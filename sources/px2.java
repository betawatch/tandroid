// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class px2 extends c4 {
    public static final Parcelable.Creator<px2> CREATOR = new ltg((byte) 24);
    public final h4a a;
    public final boolean b;
    public final boolean c;
    public final int[] d;
    public final int e;
    public final int[] f;

    public px2(h4a h4aVar, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.a = h4aVar;
        this.b = z;
        this.c = z2;
        this.d = iArr;
        this.e = i;
        this.f = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.k(parcel, 1, this.a, i);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        g6h.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        g6h.g(parcel, 4, this.d);
        g6h.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        g6h.g(parcel, 6, this.f);
        g6h.s(parcel, r);
    }
}
