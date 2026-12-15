// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ip extends c4 {
    public static final Parcelable.Creator<ip> CREATOR = p41.b;
    public static final ip d;
    public final ns2 a;
    public final boolean b;
    public boolean c;

    static {
        ip ipVar = new ip(null, false);
        ipVar.c = false;
        d = ipVar;
    }

    public ip(ns2 ns2Var, boolean z) {
        this.a = ns2Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ip)) {
            return false;
        }
        ip ipVar = (ip) obj;
        return h6f.a(this.a, ipVar.a) && this.c == ipVar.c && this.b == ipVar.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Boolean.valueOf(this.c), Boolean.valueOf(this.b)});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        return d37.o("ApiMetadata(complianceOptions=", valueOf, ")", new StringBuilder(valueOf.length() + 31));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.c) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int r = m9f.r(parcel, 20293);
        m9f.k(parcel, 1, this.a, i);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        m9f.s(parcel, r);
    }
}
