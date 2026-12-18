// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jb6 extends c4 {
    public static final Parcelable.Creator<jb6> CREATOR = new x5g((byte) 2);
    public final long a;
    public final int b;
    public final boolean c;
    public final String d;
    public final cde e;

    public jb6(long j, int i, boolean z, String str, cde cdeVar) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = cdeVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jb6)) {
            return false;
        }
        jb6 jb6Var = (jb6) obj;
        return this.a == jb6Var.a && this.b == jb6Var.b && this.c == jb6Var.c && ghf.a(this.d, jb6Var.d) && ghf.a(this.e, jb6Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str;
        StringBuilder s = nk4.s("LastLocationRequest[");
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            s.append("maxAge=");
            sfe.a(j, s);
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
                    ce8.d();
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
        cde cdeVar = this.e;
        if (cdeVar != null) {
            s.append(", impersonation=");
            s.append(cdeVar);
        }
        s.append(']');
        return s.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        hkf.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        hkf.l(parcel, 4, this.d);
        hkf.k(parcel, 5, this.e, i);
        hkf.s(parcel, r);
    }
}
