// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class q66 extends c4 {
    public static final Parcelable.Creator<q66> CREATOR = new zyf((byte) 2);
    public final long a;
    public final int b;
    public final boolean c;
    public final String d;
    public final g6e e;

    public q66(long j, int i, boolean z, String str, g6e g6eVar) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = g6eVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q66)) {
            return false;
        }
        q66 q66Var = (q66) obj;
        return this.a == q66Var.a && this.b == q66Var.b && this.c == q66Var.c && p9f.a(this.d, q66Var.d) && p9f.a(this.e, q66Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str;
        StringBuilder r = ho4.r("LastLocationRequest[");
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            r.append("maxAge=");
            v8e.a(j, r);
        }
        int i = this.b;
        if (i != 0) {
            r.append(", ");
            if (i == 0) {
                str = "GRANULARITY_PERMISSION_LEVEL";
            } else if (i == 1) {
                str = "GRANULARITY_COARSE";
            } else {
                if (i != 2) {
                    ze8.h();
                    return null;
                }
                str = "GRANULARITY_FINE";
            }
            r.append(str);
        }
        if (this.c) {
            r.append(", bypass");
        }
        String str2 = this.d;
        if (str2 != null) {
            r.append(", moduleId=");
            r.append(str2);
        }
        g6e g6eVar = this.e;
        if (g6eVar != null) {
            r.append(", impersonation=");
            r.append(g6eVar);
        }
        r.append(']');
        return r.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        vcf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        vcf.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        vcf.l(parcel, 4, this.d);
        vcf.k(parcel, 5, this.e, i);
        vcf.s(parcel, r);
    }
}
