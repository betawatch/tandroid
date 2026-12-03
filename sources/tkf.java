// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class tkf extends c4 {
    public static final Parcelable.Creator<tkf> CREATOR = new kbf((byte) 19);
    public final long a;
    public final xle b;
    public final xle c;
    public final xle d;

    public tkf(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        u2f.h(bArr);
        xle o = xle.o(bArr.length, bArr);
        u2f.h(bArr2);
        xle o2 = xle.o(bArr2.length, bArr2);
        u2f.h(bArr3);
        xle o3 = xle.o(bArr3.length, bArr3);
        this.a = j;
        this.b = o;
        this.c = o2;
        this.d = o3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof tkf)) {
            return false;
        }
        tkf tkfVar = (tkf) obj;
        return this.a == tkfVar.a && p1f.a(this.b, tkfVar.b) && p1f.a(this.c, tkfVar.c) && p1f.a(this.d, tkfVar.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), this.b, this.c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        v4f.c(parcel, 2, this.b.p());
        v4f.c(parcel, 3, this.c.p());
        v4f.c(parcel, 4, this.d.p());
        v4f.s(parcel, r);
    }
}
