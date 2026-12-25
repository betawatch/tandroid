// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ng4 extends c4 {
    public static final Parcelable.Creator<ng4> CREATOR = new u0e(18);
    public final String a;
    public final int b;
    public final long c;
    public final boolean d;

    public ng4(String str, int i, long j, boolean z) {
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
        if (obj instanceof ng4) {
            ng4 ng4Var = (ng4) obj;
            if (lif.a(this.a, ng4Var.a) && b() == ng4Var.b() && this.d == ng4Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(b()), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        at4 at4Var = new at4(this);
        at4Var.b(this.a, "name");
        at4Var.b(Long.valueOf(b()), "version");
        at4Var.b(Boolean.valueOf(this.d), "is_fully_rolled_out");
        return at4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 1, this.a);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        long b = b();
        nlf.q(parcel, 3, 8);
        parcel.writeLong(b);
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        nlf.s(parcel, r);
    }

    public ng4(String str, long j) {
        this(str, -1, j, false);
    }
}
