// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class t16 extends c4 {
    public static final Parcelable.Creator<t16> CREATOR = new cpf((byte) 2);
    public final long a;
    public final int b;
    public final boolean c;
    public final String d;
    public final hwd e;

    public t16(long j, int i, boolean z, String str, hwd hwdVar) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = hwdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t16)) {
            return false;
        }
        t16 t16Var = (t16) obj;
        return this.a == t16Var.a && this.b == t16Var.b && this.c == t16Var.c && nze.a(this.d, t16Var.d) && nze.a(this.e, t16Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str;
        StringBuilder s = se4.s("LastLocationRequest[");
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            s.append("maxAge=");
            yyd.a(j, s);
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
                    vd8.d();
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
        hwd hwdVar = this.e;
        if (hwdVar != null) {
            s.append(", impersonation=");
            s.append(hwdVar);
        }
        s.append(']');
        return s.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        u2f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        u2f.l(parcel, 4, this.d);
        u2f.k(parcel, 5, this.e, i);
        u2f.s(parcel, r);
    }
}
