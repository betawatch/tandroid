// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class osf extends c4 {
    public static final Parcelable.Creator<osf> CREATOR = new fjf((byte) 19);
    public final long a;
    public final ste b;
    public final ste c;
    public final ste d;

    public osf(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        saf.h(bArr);
        ste o = ste.o(bArr.length, bArr);
        saf.h(bArr2);
        ste o2 = ste.o(bArr2.length, bArr2);
        saf.h(bArr3);
        ste o3 = ste.o(bArr3.length, bArr3);
        this.a = j;
        this.b = o;
        this.c = o2;
        this.d = o3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof osf)) {
            return false;
        }
        osf osfVar = (osf) obj;
        return this.a == osfVar.a && p9f.a(this.b, osfVar.b) && p9f.a(this.c, osfVar.c) && p9f.a(this.d, osfVar.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), this.b, this.c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        vcf.c(parcel, 2, this.b.p());
        vcf.c(parcel, 3, this.c.p());
        vcf.c(parcel, 4, this.d.p());
        vcf.s(parcel, r);
    }
}
