// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class gvd extends c4 {
    public static final Parcelable.Creator<gvd> CREATOR = new rxd((byte) 15);
    public final long a;
    public final hg5[] b;
    public final int c;
    public final boolean d;

    public gvd(long j, hg5[] hg5VarArr, int i, boolean z) {
        this.a = j;
        this.b = hg5VarArr;
        this.d = z;
        if (z) {
            this.c = i;
        } else {
            this.c = -1;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        m1f.o(parcel, 3, this.b, i);
        m1f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        m1f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        m1f.s(parcel, r);
    }
}
