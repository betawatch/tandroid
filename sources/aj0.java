// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class aj0 extends e4 {
    public static final Parcelable.Creator<aj0> CREATOR = new reg((byte) 17);
    public final zi0 a;
    public final wi0 b;
    public final String c;
    public final boolean d;
    public final int e;
    public final yi0 f;
    public final xi0 h;
    public final boolean n;

    public aj0(zi0 zi0Var, wi0 wi0Var, String str, boolean z, int i, yi0 yi0Var, xi0 xi0Var, boolean z2) {
        c7i.h(zi0Var);
        this.a = zi0Var;
        c7i.h(wi0Var);
        this.b = wi0Var;
        this.c = str;
        this.d = z;
        this.e = i;
        this.f = yi0Var == null ? new yi0(false, null, null) : yi0Var;
        this.h = xi0Var == null ? new xi0(null, false) : xi0Var;
        this.n = z2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof aj0)) {
            return false;
        }
        aj0 aj0Var = (aj0) obj;
        return y5i.a(this.a, aj0Var.a) && y5i.a(this.b, aj0Var.b) && y5i.a(this.f, aj0Var.f) && y5i.a(this.h, aj0Var.h) && y5i.a(this.c, aj0Var.c) && this.d == aj0Var.d && this.e == aj0Var.e && this.n == aj0Var.n;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.f, this.h, this.c, Boolean.valueOf(this.d), Integer.valueOf(this.e), Boolean.valueOf(this.n)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.k(parcel, 1, this.a, i);
        c9i.k(parcel, 2, this.b, i);
        c9i.l(parcel, 3, this.c);
        c9i.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        c9i.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        c9i.k(parcel, 6, this.f, i);
        c9i.k(parcel, 7, this.h, i);
        c9i.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        c9i.s(parcel, r);
    }
}
