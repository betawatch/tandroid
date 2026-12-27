// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ic6 extends c4 {
    public static final Parcelable.Creator<ic6> CREATOR = new bqh((byte) 2);
    public final long a;
    public final int b;
    public final boolean c;
    public final String d;
    public final kxf e;

    public ic6(long j, int i, boolean z, String str, kxf kxfVar) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = kxfVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ic6)) {
            return false;
        }
        ic6 ic6Var = (ic6) obj;
        return this.a == ic6Var.a && this.b == ic6Var.b && this.c == ic6Var.c && m1h.a(this.d, ic6Var.d) && m1h.a(this.e, ic6Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str;
        StringBuilder s = jl4.s("LastLocationRequest[");
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            s.append("maxAge=");
            zzf.a(j, s);
        }
        int i = this.b;
        if (i != 0) {
            s.append(", ");
            if (i == 0) {
                str = "GRANULARITY_PERMISSION_LEVEL";
            } else if (i == 1) {
                str = "GRANULARITY_COARSE";
            } else {
                if (i != 2) {
                    le8.d();
                    return null;
                }
                str = "GRANULARITY_FINE";
            }
            s.append(str);
        }
        if (this.c) {
            s.append(", bypass");
        }
        String str2 = this.d;
        if (str2 != null) {
            s.append(", moduleId=");
            s.append(str2);
        }
        kxf kxfVar = this.e;
        if (kxfVar != null) {
            s.append(", impersonation=");
            s.append(kxfVar);
        }
        s.append(']');
        return s.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        s4h.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        s4h.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        s4h.l(parcel, 4, this.d);
        s4h.k(parcel, 5, this.e, i);
        s4h.s(parcel, r);
    }
}
