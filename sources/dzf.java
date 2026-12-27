// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class dzf extends c4 {
    public static final Parcelable.Creator<dzf> CREATOR = new n1g((byte) 15);
    public final long a;
    public final qq5[] b;
    public final int c;
    public final boolean d;

    public dzf(long j, qq5[] qq5VarArr, int i, boolean z) {
        this.a = j;
        this.b = qq5VarArr;
        this.d = z;
        if (z) {
            this.c = i;
        } else {
            this.c = -1;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        g6h.o(parcel, 3, this.b, i);
        g6h.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        g6h.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        g6h.s(parcel, r);
    }
}
