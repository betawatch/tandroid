// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class r26 extends c4 {
    public static final Parcelable.Creator<r26> CREATOR = new eqf((byte) 2);
    public final long a;
    public final int b;
    public final boolean c;
    public final String d;
    public final kxd e;

    public r26(long j, int i, boolean z, String str, kxd kxdVar) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = kxdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r26)) {
            return false;
        }
        r26 r26Var = (r26) obj;
        return this.a == r26Var.a && this.b == r26Var.b && this.c == r26Var.c && r0f.a(this.d, r26Var.d) && r0f.a(this.e, r26Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str;
        StringBuilder s = of4.s("LastLocationRequest[");
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            s.append("maxAge=");
            a0e.a(j, s);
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
                    ze8.d();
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
        kxd kxdVar = this.e;
        if (kxdVar != null) {
            s.append(", impersonation=");
            s.append(kxdVar);
        }
        s.append(']');
        return s.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        x3f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        x3f.l(parcel, 4, this.d);
        x3f.k(parcel, 5, this.e, i);
        x3f.s(parcel, r);
    }
}
