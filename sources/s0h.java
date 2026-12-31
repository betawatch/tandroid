// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class s0h extends e4 {
    public static final Parcelable.Creator<s0h> CREATOR = new d3h((byte) 15);
    public final long a;
    public final ci5[] b;
    public final int c;
    public final boolean d;

    public s0h(long j, ci5[] ci5VarArr, int i, boolean z) {
        this.a = j;
        this.b = ci5VarArr;
        this.d = z;
        if (z) {
            this.c = i;
        } else {
            this.c = -1;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        o8i.o(parcel, 3, this.b, i);
        o8i.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        o8i.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        o8i.s(parcel, r);
    }
}
