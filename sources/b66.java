// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class b66 extends c4 {
    public static final Parcelable.Creator<b66> CREATOR = new nvf((byte) 2);
    public final long a;
    public final int b;
    public final boolean c;
    public final String d;
    public final t2e e;

    public b66(long j, int i, boolean z, String str, t2e t2eVar) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = t2eVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b66)) {
            return false;
        }
        b66 b66Var = (b66) obj;
        return this.a == b66Var.a && this.b == b66Var.b && this.c == b66Var.c && h6f.a(this.d, b66Var.d) && h6f.a(this.e, b66Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str;
        StringBuilder r = io4.r("LastLocationRequest[");
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            r.append("maxAge=");
            j5e.a(j, r);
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
                    id8.h();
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
        t2e t2eVar = this.e;
        if (t2eVar != null) {
            r.append(", impersonation=");
            r.append(t2eVar);
        }
        r.append(']');
        return r.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        m9f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        m9f.l(parcel, 4, this.d);
        m9f.k(parcel, 5, this.e, i);
        m9f.s(parcel, r);
    }
}
