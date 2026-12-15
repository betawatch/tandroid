// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class c66 extends c4 {
    public static final Parcelable.Creator<c66> CREATOR = new pvf((byte) 2);
    public final long a;
    public final int b;
    public final boolean c;
    public final String d;
    public final v2e e;

    public c66(long j, int i, boolean z, String str, v2e v2eVar) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = v2eVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c66)) {
            return false;
        }
        c66 c66Var = (c66) obj;
        return this.a == c66Var.a && this.b == c66Var.b && this.c == c66Var.c && j6f.a(this.d, c66Var.d) && j6f.a(this.e, c66Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str;
        StringBuilder r = jo4.r("LastLocationRequest[");
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            r.append("maxAge=");
            l5e.a(j, r);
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
                    jd8.h();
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
        v2e v2eVar = this.e;
        if (v2eVar != null) {
            r.append(", impersonation=");
            r.append(v2eVar);
        }
        r.append(']');
        return r.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        o9f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        o9f.l(parcel, 4, this.d);
        o9f.k(parcel, 5, this.e, i);
        o9f.s(parcel, r);
    }
}
