// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class bpf extends c4 {
    public static final Parcelable.Creator<bpf> CREATOR = new sff((byte) 19);
    public final long a;
    public final gqe b;
    public final gqe c;
    public final gqe d;

    public bpf(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        j7f.h(bArr);
        gqe o = gqe.o(bArr.length, bArr);
        j7f.h(bArr2);
        gqe o2 = gqe.o(bArr2.length, bArr2);
        j7f.h(bArr3);
        gqe o3 = gqe.o(bArr3.length, bArr3);
        this.a = j;
        this.b = o;
        this.c = o2;
        this.d = o3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bpf)) {
            return false;
        }
        bpf bpfVar = (bpf) obj;
        return this.a == bpfVar.a && h6f.a(this.b, bpfVar.b) && h6f.a(this.c, bpfVar.c) && h6f.a(this.d, bpfVar.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), this.b, this.c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        m9f.c(parcel, 2, this.b.p());
        m9f.c(parcel, 3, this.c.p());
        m9f.c(parcel, 4, this.d.p());
        m9f.s(parcel, r);
    }
}
