// default package

import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class gl1 extends kr5 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final kr5[] f;

    public gl1(String str, boolean z, boolean z2, String[] strArr, kr5[] kr5VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = kr5VarArr;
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
