// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ak0 extends c4 {
    public static final Parcelable.Creator<ak0> CREATOR = new mbf((byte) 17);
    public final zj0 a;
    public final wj0 b;
    public final String c;
    public final boolean d;
    public final int e;
    public final yj0 f;
    public final xj0 h;
    public final boolean n;

    public ak0(zj0 zj0Var, wj0 wj0Var, String str, boolean z, int i, yj0 yj0Var, xj0 xj0Var, boolean z2) {
        t2h.h(zj0Var);
        this.a = zj0Var;
        t2h.h(wj0Var);
        this.b = wj0Var;
        this.c = str;
        this.d = z;
        this.e = i;
        this.f = yj0Var == null ? new yj0(false, null, null) : yj0Var;
        this.h = xj0Var == null ? new xj0(null, false) : xj0Var;
        this.n = z2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ak0)) {
            return false;
        }
        ak0 ak0Var = (ak0) obj;
        return m1h.a(this.a, ak0Var.a) && m1h.a(this.b, ak0Var.b) && m1h.a(this.f, ak0Var.f) && m1h.a(this.h, ak0Var.h) && m1h.a(this.c, ak0Var.c) && this.d == ak0Var.d && this.e == ak0Var.e && this.n == ak0Var.n;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.f, this.h, this.c, Boolean.valueOf(this.d), Integer.valueOf(this.e), Boolean.valueOf(this.n)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.k(parcel, 1, this.a, i);
        s4h.k(parcel, 2, this.b, i);
        s4h.l(parcel, 3, this.c);
        s4h.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        s4h.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        s4h.k(parcel, 6, this.f, i);
        s4h.k(parcel, 7, this.h, i);
        s4h.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        s4h.s(parcel, r);
    }
}
