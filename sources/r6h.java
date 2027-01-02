// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class r6h extends e4 {
    public static final Parcelable.Creator<r6h> CREATOR = new vbh((byte) 2);
    public final doi a;
    public byte[] b;
    public final int[] c;
    public final String[] d;
    public final int[] e;
    public final byte[][] f;
    public final b74[] h;
    public final boolean n;
    public final vph r;

    public r6h(doi doiVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, b74[] b74VarArr) {
        this.a = doiVar;
        this.b = bArr;
        this.c = iArr;
        this.d = strArr;
        this.r = null;
        this.e = iArr2;
        this.f = bArr2;
        this.h = b74VarArr;
        this.n = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r6h) {
            r6h r6hVar = (r6h) obj;
            if (y5i.a(this.a, r6hVar.a) && Arrays.equals(this.b, r6hVar.b) && Arrays.equals(this.c, r6hVar.c) && Arrays.equals(this.d, r6hVar.d) && y5i.a(this.r, r6hVar.r) && y5i.a(null, null) && y5i.a(null, null) && Arrays.equals(this.e, r6hVar.e) && Arrays.deepEquals(this.f, r6hVar.f) && Arrays.equals(this.h, r6hVar.h) && this.n == r6hVar.n) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.r, null, null, this.e, this.f, this.h, Boolean.valueOf(this.n)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LogEventParcelable[");
        sb.append(this.a);
        sb.append(", LogEventBytes: ");
        byte[] bArr = this.b;
        sb.append(bArr == null ? null : new String(bArr));
        sb.append(", TestCodes: ");
        sb.append(Arrays.toString(this.c));
        sb.append(", MendelPackages: ");
        sb.append(Arrays.toString(this.d));
        sb.append(", LogEvent: ");
        sb.append(this.r);
        sb.append(", ExtensionProducer: null, VeProducer: null, ExperimentIDs: ");
        sb.append(Arrays.toString(this.e));
        sb.append(", ExperimentTokens: ");
        sb.append(Arrays.toString(this.f));
        sb.append(", ExperimentTokensParcelables: ");
        sb.append(Arrays.toString(this.h));
        sb.append(", AddPhenotypeExperimentTokens: ");
        sb.append(this.n);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.k(parcel, 2, this.a, i);
        c9i.c(parcel, 3, this.b);
        c9i.g(parcel, 4, this.c);
        c9i.m(parcel, 5, this.d);
        c9i.g(parcel, 6, this.e);
        c9i.d(parcel, 7, this.f);
        c9i.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        c9i.o(parcel, 9, this.h, i);
        c9i.s(parcel, r);
    }

    public r6h(doi doiVar, vph vphVar) {
        this.a = doiVar;
        this.r = vphVar;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.n = true;
    }
}
