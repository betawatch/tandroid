// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class oxf extends c4 {
    public static final Parcelable.Creator<oxf> CREATOR = new yzf((byte) 15);
    public final long a;
    public final oq5[] b;
    public final int c;
    public final boolean d;

    public oxf(long j, oq5[] oq5VarArr, int i, boolean z) {
        this.a = j;
        this.b = oq5VarArr;
        this.d = z;
        if (z) {
            this.c = i;
        } else {
            this.c = -1;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        s4h.o(parcel, 3, this.b, i);
        s4h.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        s4h.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        s4h.s(parcel, r);
    }
}
