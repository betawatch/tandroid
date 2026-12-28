// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class m66 extends c4 {
    public static final Parcelable.Creator<m66> CREATOR = new xhi((byte) 2);
    public final long a;
    public final int b;
    public final boolean c;
    public final String d;
    public final gpg e;

    public m66(long j, int i, boolean z, String str, gpg gpgVar) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = gpgVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m66)) {
            return false;
        }
        m66 m66Var = (m66) obj;
        return this.a == m66Var.a && this.b == m66Var.b && this.c == m66Var.c && tth.a(this.d, m66Var.d) && tth.a(this.e, m66Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str;
        StringBuilder s = rh4.s("LastLocationRequest[");
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            s.append("maxAge=");
            vrg.a(j, s);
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
                    q78.d();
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
        gpg gpgVar = this.e;
        if (gpgVar != null) {
            s.append(", impersonation=");
            s.append(gpgVar);
        }
        s.append(']');
        return s.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        wwh.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        wwh.l(parcel, 4, this.d);
        wwh.k(parcel, 5, this.e, i);
        wwh.s(parcel, r);
    }
}
