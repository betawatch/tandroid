// default package

import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gl1 extends hs5 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final hs5[] f;

    public gl1(String str, boolean z, boolean z2, String[] strArr, hs5[] hs5VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = hs5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gl1.class != obj.getClass()) {
            return false;
        }
        gl1 gl1Var = (gl1) obj;
        return this.c == gl1Var.c && this.d == gl1Var.d && this.b.equals(gl1Var.b) && Arrays.equals(this.e, gl1Var.e) && Arrays.equals(this.f, gl1Var.f);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((527 + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31);
    }
}
