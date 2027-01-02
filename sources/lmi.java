// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lmi extends e4 {
    public static final Parcelable.Creator<lmi> CREATOR = new edi((byte) 19);
    public final long a;
    public final tnh b;
    public final tnh c;
    public final tnh d;

    public lmi(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        c7i.h(bArr);
        tnh o = tnh.o(bArr.length, bArr);
        c7i.h(bArr2);
        tnh o2 = tnh.o(bArr2.length, bArr2);
        c7i.h(bArr3);
        tnh o3 = tnh.o(bArr3.length, bArr3);
        this.a = j;
        this.b = o;
        this.c = o2;
        this.d = o3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lmi)) {
            return false;
        }
        lmi lmiVar = (lmi) obj;
        return this.a == lmiVar.a && y5i.a(this.b, lmiVar.b) && y5i.a(this.c, lmiVar.c) && y5i.a(this.d, lmiVar.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), this.b, this.c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        c9i.c(parcel, 2, this.b.p());
        c9i.c(parcel, 3, this.c.p());
        c9i.c(parcel, 4, this.d.p());
        c9i.s(parcel, r);
    }
}
