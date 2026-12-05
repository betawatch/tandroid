// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class j10 {
    public static final j10 d = new i10().a();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public j10(i10 i10Var) {
        this.a = i10Var.a;
        this.b = i10Var.b;
        this.c = i10Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j10.class != obj.getClass()) {
            return false;
        }
        j10 j10Var = (j10) obj;
        return this.a == j10Var.a && this.b == j10Var.b && this.c == j10Var.c;
    }

    public final int hashCode() {
        return ((this.a ? 1 : 0) << 2) + ((this.b ? 1 : 0) << 1) + (this.c ? 1 : 0);
    }
}
