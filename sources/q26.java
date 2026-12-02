// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class q26 extends c4 {
    public static final Parcelable.Creator<q26> CREATOR = new fqf((byte) 2);
    public final long a;
    public final int b;
    public final boolean c;
    public final String d;
    public final lxd e;

    public q26(long j, int i, boolean z, String str, lxd lxdVar) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = lxdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q26)) {
            return false;
        }
        q26 q26Var = (q26) obj;
        return this.a == q26Var.a && this.b == q26Var.b && this.c == q26Var.c && s0f.a(this.d, q26Var.d) && s0f.a(this.e, q26Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str;
        StringBuilder s = nf4.s("LastLocationRequest[");
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            s.append("maxAge=");
            b0e.a(j, s);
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
                    af8.d();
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
        lxd lxdVar = this.e;
        if (lxdVar != null) {
            s.append(", impersonation=");
            s.append(lxdVar);
        }
        s.append(']');
        return s.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        y3f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        y3f.l(parcel, 4, this.d);
        y3f.k(parcel, 5, this.e, i);
        y3f.s(parcel, r);
    }
}
