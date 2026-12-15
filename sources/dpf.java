// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class dpf extends c4 {
    public static final Parcelable.Creator<dpf> CREATOR = new uff((byte) 19);
    public final long a;
    public final iqe b;
    public final iqe c;
    public final iqe d;

    public dpf(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        l7f.h(bArr);
        iqe o = iqe.o(bArr.length, bArr);
        l7f.h(bArr2);
        iqe o2 = iqe.o(bArr2.length, bArr2);
        l7f.h(bArr3);
        iqe o3 = iqe.o(bArr3.length, bArr3);
        this.a = j;
        this.b = o;
        this.c = o2;
        this.d = o3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dpf)) {
            return false;
        }
        dpf dpfVar = (dpf) obj;
        return this.a == dpfVar.a && j6f.a(this.b, dpfVar.b) && j6f.a(this.c, dpfVar.c) && j6f.a(this.d, dpfVar.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), this.b, this.c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        o9f.c(parcel, 2, this.b.p());
        o9f.c(parcel, 3, this.c.p());
        o9f.c(parcel, 4, this.d.p());
        o9f.s(parcel, r);
    }
}
