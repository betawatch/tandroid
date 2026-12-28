// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class kpg extends c4 {
    public static final Parcelable.Creator<kpg> CREATOR = new urg((byte) 15);
    public final long a;
    public final cl5[] b;
    public final int c;
    public final boolean d;

    public kpg(long j, cl5[] cl5VarArr, int i, boolean z) {
        this.a = j;
        this.b = cl5VarArr;
        this.d = z;
        if (z) {
            this.c = i;
        } else {
            this.c = -1;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        wwh.o(parcel, 3, this.b, i);
        wwh.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        wwh.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        wwh.s(parcel, r);
    }
}
