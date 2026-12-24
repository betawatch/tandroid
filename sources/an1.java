// default package

import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class an1 extends iy5 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final iy5[] f;

    public an1(String str, boolean z, boolean z2, String[] strArr, iy5[] iy5VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = iy5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || an1.class != obj.getClass()) {
            return false;
        }
        an1 an1Var = (an1) obj;
        return this.c == an1Var.c && this.d == an1Var.d && this.b.equals(an1Var.b) && Arrays.equals(this.e, an1Var.e) && Arrays.equals(this.f, an1Var.f);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((527 + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31);
    }
}
