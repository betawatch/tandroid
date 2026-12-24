// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class nsf extends c4 {
    public static final Parcelable.Creator<nsf> CREATOR = new ejf((byte) 19);
    public final long a;
    public final ste b;
    public final ste c;
    public final ste d;

    public nsf(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        raf.h(bArr);
        ste o = ste.o(bArr.length, bArr);
        raf.h(bArr2);
        ste o2 = ste.o(bArr2.length, bArr2);
        raf.h(bArr3);
        ste o3 = ste.o(bArr3.length, bArr3);
        this.a = j;
        this.b = o;
        this.c = o2;
        this.d = o3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nsf)) {
            return false;
        }
        nsf nsfVar = (nsf) obj;
        return this.a == nsfVar.a && o9f.a(this.b, nsfVar.b) && o9f.a(this.c, nsfVar.c) && o9f.a(this.d, nsfVar.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), this.b, this.c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        ucf.c(parcel, 2, this.b.p());
        ucf.c(parcel, 3, this.c.p());
        ucf.c(parcel, 4, this.d.p());
        ucf.s(parcel, r);
    }
}
