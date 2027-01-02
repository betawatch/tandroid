// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class a94 extends e4 {
    public static final Parcelable.Creator<a94> CREATOR = new wmg(18);
    public final String a;
    public final int b;
    public final long c;
    public final boolean d;

    public a94(long j, String str, int i, boolean z) {
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    public final long b() {
        long j = this.c;
        return j == -1 ? this.b : j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a94) {
            a94 a94Var = (a94) obj;
            if (y5i.a(this.a, a94Var.a) && b() == a94Var.b() && this.d == a94Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(b()), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        nf3 nf3Var = new nf3(this);
        nf3Var.b(this.a, "name");
        nf3Var.b(Long.valueOf(b()), "version");
        nf3Var.b(Boolean.valueOf(this.d), "is_fully_rolled_out");
        return nf3Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 1, this.a);
        c9i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        long b = b();
        c9i.q(parcel, 3, 8);
        parcel.writeLong(b);
        c9i.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        c9i.s(parcel, r);
    }

    public a94(String str, long j) {
        this(j, str, -1, false);
    }
}
