// default package

import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class cn5 {
    public final ur4 a;
    public final String b;
    public final String c;

    public cn5(ur4 ur4Var, String str, String str2) {
        tr4 a = ur4Var.a();
        a.a = null;
        a.l = null;
        this.a = new ur4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cn5)) {
            return false;
        }
        cn5 cn5Var = (cn5) obj;
        return this.a.equals(cn5Var.a) && Objects.equals(this.b, cn5Var.b) && Objects.equals(this.c, cn5Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
