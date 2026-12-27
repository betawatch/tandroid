// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class sag extends c4 {
    public static final Parcelable.Creator<sag> CREATOR = new mag((byte) 12);
    public final kmg a;
    public final kmg b;

    public sag(kmg kmgVar, kmg kmgVar2) {
        this.a = kmgVar;
        this.b = kmgVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof sag)) {
            return false;
        }
        sag sagVar = (sag) obj;
        return a3h.a(this.a, sagVar.a) && a3h.a(this.b, sagVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        kmg kmgVar = this.a;
        g6h.c(parcel, 1, kmgVar == null ? null : kmgVar.p());
        kmg kmgVar2 = this.b;
        g6h.c(parcel, 2, kmgVar2 != null ? kmgVar2.p() : null);
        g6h.s(parcel, r);
    }
}
