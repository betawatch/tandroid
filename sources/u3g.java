// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class u3g extends c4 {
    public static final Parcelable.Creator<u3g> CREATOR = new y8g((byte) 2);
    public final ilh a;
    public byte[] b;
    public final int[] c;
    public final String[] d;
    public final int[] e;
    public final byte[][] f;
    public final he4[] h;
    public final boolean n;
    public final ymg r;

    public u3g(ilh ilhVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, he4[] he4VarArr) {
        this.a = ilhVar;
        this.b = bArr;
        this.c = iArr;
        this.d = strArr;
        this.r = null;
        this.e = iArr2;
        this.f = bArr2;
        this.h = he4VarArr;
        this.n = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u3g) {
            u3g u3gVar = (u3g) obj;
            if (m1h.a(this.a, u3gVar.a) && Arrays.equals(this.b, u3gVar.b) && Arrays.equals(this.c, u3gVar.c) && Arrays.equals(this.d, u3gVar.d) && m1h.a(this.r, u3gVar.r) && m1h.a(null, null) && m1h.a(null, null) && Arrays.equals(this.e, u3gVar.e) && Arrays.deepEquals(this.f, u3gVar.f) && Arrays.equals(this.h, u3gVar.h) && this.n == u3gVar.n) {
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
        int r = s4h.r(parcel, 20293);
        s4h.k(parcel, 2, this.a, i);
        s4h.c(parcel, 3, this.b);
        s4h.g(parcel, 4, this.c);
        s4h.m(parcel, 5, this.d);
        s4h.g(parcel, 6, this.e);
        s4h.d(parcel, 7, this.f);
        s4h.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        s4h.o(parcel, 9, this.h, i);
        s4h.s(parcel, r);
    }

    public u3g(ilh ilhVar, ymg ymgVar) {
        this.a = ilhVar;
        this.r = ymgVar;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.n = true;
    }
}
