// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ik1 extends xo5 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final xo5[] f;

    public ik1(String str, boolean z, boolean z2, String[] strArr, xo5[] xo5VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = xo5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ik1.class != obj.getClass()) {
            return false;
        }
        ik1 ik1Var = (ik1) obj;
        return this.c == ik1Var.c && this.d == ik1Var.d && this.b.equals(ik1Var.b) && Arrays.equals(this.e, ik1Var.e) && Arrays.equals(this.f, ik1Var.f);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((527 + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31);
    }
}
