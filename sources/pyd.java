// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class pyd extends c4 {
    public static final Parcelable.Creator<pyd> CREATOR = new z0e((byte) 15);
    public final long a;
    public final ji5[] b;
    public final int c;
    public final boolean d;

    public pyd(long j, ji5[] ji5VarArr, int i, boolean z) {
        this.a = j;
        this.b = ji5VarArr;
        this.d = z;
        if (z) {
            this.c = i;
        } else {
            this.c = -1;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        v4f.o(parcel, 3, this.b, i);
        v4f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        v4f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        v4f.s(parcel, r);
    }
}
