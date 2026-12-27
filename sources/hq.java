// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hq extends c4 {
    public static final Parcelable.Creator<hq> CREATOR = a61.b;
    public static final hq d;
    public final nu2 a;
    public final boolean b;
    public boolean c;

    static {
        hq hqVar = new hq(null, false);
        hqVar.c = false;
        d = hqVar;
    }

    public hq(nu2 nu2Var, boolean z) {
        this.a = nu2Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hq)) {
            return false;
        }
        hq hqVar = (hq) obj;
        return a3h.a(this.a, hqVar.a) && this.c == hqVar.c && this.b == hqVar.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Boolean.valueOf(this.c), Boolean.valueOf(this.b)});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        return qz6.p("ApiMetadata(complianceOptions=", valueOf, ")", new StringBuilder(valueOf.length() + 31));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.c) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int r = g6h.r(parcel, 20293);
        g6h.k(parcel, 1, this.a, i);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        g6h.s(parcel, r);
    }
}
