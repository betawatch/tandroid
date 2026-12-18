// default package

import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class cm1 extends bx5 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final bx5[] f;

    public cm1(String str, boolean z, boolean z2, String[] strArr, bx5[] bx5VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = bx5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cm1.class != obj.getClass()) {
            return false;
        }
        cm1 cm1Var = (cm1) obj;
        return this.c == cm1Var.c && this.d == cm1Var.d && this.b.equals(cm1Var.b) && Arrays.equals(this.e, cm1Var.e) && Arrays.equals(this.f, cm1Var.f);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((527 + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31);
    }
}
