// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class q06 extends c4 {
    public static final Parcelable.Creator<q06> CREATOR = new knf((byte) 2);
    public final long a;
    public final int b;
    public final boolean c;
    public final String d;
    public final pud e;

    public q06(long j, int i, boolean z, String str, pud pudVar) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = pudVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q06)) {
            return false;
        }
        q06 q06Var = (q06) obj;
        return this.a == q06Var.a && this.b == q06Var.b && this.c == q06Var.c && txe.a(this.d, q06Var.d) && txe.a(this.e, q06Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str;
        StringBuilder r = me4.r("LastLocationRequest[");
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            r.append("maxAge=");
            fxd.a(j, r);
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
                    q09.c();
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
        pud pudVar = this.e;
        if (pudVar != null) {
            r.append(", impersonation=");
            r.append(pudVar);
        }
        r.append(']');
        return r.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        a1f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        a1f.l(parcel, 4, this.d);
        a1f.k(parcel, 5, this.e, i);
        a1f.s(parcel, r);
    }
}
