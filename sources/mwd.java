// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class mwd extends c4 {
    public static final Parcelable.Creator<mwd> CREATOR = new xyd((byte) 15);
    public final long a;
    public final qg5[] b;
    public final int c;
    public final boolean d;

    public mwd(long j, qg5[] qg5VarArr, int i, boolean z) {
        this.a = j;
        this.b = qg5VarArr;
        this.d = z;
        if (z) {
            this.c = i;
        } else {
            this.c = -1;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        u2f.o(parcel, 3, this.b, i);
        u2f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        u2f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        u2f.s(parcel, r);
    }
}
