// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class hnf extends c4 {
    public static final Parcelable.Creator<hnf> CREATOR = new ydf((byte) 19);
    public final long a;
    public final loe b;
    public final loe c;
    public final loe d;

    public hnf(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        o5f.h(bArr);
        loe o = loe.o(bArr.length, bArr);
        o5f.h(bArr2);
        loe o2 = loe.o(bArr2.length, bArr2);
        o5f.h(bArr3);
        loe o3 = loe.o(bArr3.length, bArr3);
        this.a = j;
        this.b = o;
        this.c = o2;
        this.d = o3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hnf)) {
            return false;
        }
        hnf hnfVar = (hnf) obj;
        return this.a == hnfVar.a && m4f.a(this.b, hnfVar.b) && m4f.a(this.c, hnfVar.c) && m4f.a(this.d, hnfVar.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), this.b, this.c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        r7f.c(parcel, 2, this.b.p());
        r7f.c(parcel, 3, this.c.p());
        r7f.c(parcel, 4, this.d.p());
        r7f.s(parcel, r);
    }
}
