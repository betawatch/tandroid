// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pjh extends c4 {
    public static final Parcelable.Creator<pjh> CREATOR = new gah((byte) 19);
    public final long a;
    public final vkg b;
    public final vkg c;
    public final vkg d;

    public pjh(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        t2h.h(bArr);
        vkg o = vkg.o(bArr.length, bArr);
        t2h.h(bArr2);
        vkg o2 = vkg.o(bArr2.length, bArr2);
        t2h.h(bArr3);
        vkg o3 = vkg.o(bArr3.length, bArr3);
        this.a = j;
        this.b = o;
        this.c = o2;
        this.d = o3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pjh)) {
            return false;
        }
        pjh pjhVar = (pjh) obj;
        return this.a == pjhVar.a && m1h.a(this.b, pjhVar.b) && m1h.a(this.c, pjhVar.c) && m1h.a(this.d, pjhVar.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), this.b, this.c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        s4h.c(parcel, 2, this.b.p());
        s4h.c(parcel, 3, this.c.p());
        s4h.c(parcel, 4, this.d.p());
        s4h.s(parcel, r);
    }
}
