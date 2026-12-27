// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qpg extends c4 {
    public static final Parcelable.Creator<qpg> CREATOR = new mag((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public qpg(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        g6h.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        g6h.p(parcel, 4, this.c);
        g6h.s(parcel, r);
    }
}
