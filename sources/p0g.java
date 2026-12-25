// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class p0g extends c4 {
    public static final Parcelable.Creator<p0g> CREATOR = new grf((byte) 19);
    public final long a;
    public final v1f b;
    public final v1f c;
    public final v1f d;

    public p0g(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        rjf.h(bArr);
        v1f o = v1f.o(bArr.length, bArr);
        rjf.h(bArr2);
        v1f o2 = v1f.o(bArr2.length, bArr2);
        rjf.h(bArr3);
        v1f o3 = v1f.o(bArr3.length, bArr3);
        this.a = j;
        this.b = o;
        this.c = o2;
        this.d = o3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p0g)) {
            return false;
        }
        p0g p0gVar = (p0g) obj;
        return this.a == p0gVar.a && lif.a(this.b, p0gVar.b) && lif.a(this.c, p0gVar.c) && lif.a(this.d, p0gVar.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), this.b, this.c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        nlf.c(parcel, 2, this.b.p());
        nlf.c(parcel, 3, this.c.p());
        nlf.c(parcel, 4, this.d.p());
        nlf.s(parcel, r);
    }
}
