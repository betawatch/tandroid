// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class t10 {
    public static final t10 d = new s10().a();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public t10(s10 s10Var) {
        this.a = s10Var.a;
        this.b = s10Var.b;
        this.c = s10Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t10.class != obj.getClass()) {
            return false;
        }
        t10 t10Var = (t10) obj;
        return this.a == t10Var.a && this.b == t10Var.b && this.c == t10Var.c;
    }

    public final int hashCode() {
        return ((this.a ? 1 : 0) << 2) + ((this.b ? 1 : 0) << 1) + (this.c ? 1 : 0);
    }
}
