// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class a16 extends e4 {
    public static final Parcelable.Creator<a16> CREATOR = new vsi((byte) 2);
    public final long a;
    public final int b;
    public final boolean c;
    public final String d;
    public final h0h e;

    public a16(long j, int i, boolean z, String str, h0h h0hVar) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = h0hVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a16)) {
            return false;
        }
        a16 a16Var = (a16) obj;
        return this.a == a16Var.a && this.b == a16Var.b && this.c == a16Var.c && y5i.a(this.d, a16Var.d) && y5i.a(this.e, a16Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str;
        StringBuilder t = vd4.t("LastLocationRequest[");
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            t.append("maxAge=");
            x2h.a(j, t);
        }
        int i = this.b;
        if (i != 0) {
            t.append(", ");
            if (i == 0) {
                str = "GRANULARITY_PERMISSION_LEVEL";
            } else if (i == 1) {
                str = "GRANULARITY_COARSE";
            } else {
                if (i != 2) {
                    r28.d();
                    return null;
                }
                str = "GRANULARITY_FINE";
            }
            t.append(str);
        }
        if (this.c) {
            t.append(", bypass");
        }
        String str2 = this.d;
        if (str2 != null) {
            t.append(", moduleId=");
            t.append(str2);
        }
        h0h h0hVar = this.e;
        if (h0hVar != null) {
            t.append(", impersonation=");
            t.append(h0hVar);
        }
        t.append(']');
        return t.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        c9i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        c9i.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        c9i.l(parcel, 4, this.d);
        c9i.k(parcel, 5, this.e, i);
        c9i.s(parcel, r);
    }
}
