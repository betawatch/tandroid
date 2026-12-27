// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class um1 extends zx5 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final zx5[] f;

    public um1(String str, boolean z, boolean z2, String[] strArr, zx5[] zx5VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = zx5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || um1.class != obj.getClass()) {
            return false;
        }
        um1 um1Var = (um1) obj;
        return this.c == um1Var.c && this.d == um1Var.d && this.b.equals(um1Var.b) && Arrays.equals(this.e, um1Var.e) && Arrays.equals(this.f, um1Var.f);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((527 + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31);
    }
}
