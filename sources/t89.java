// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class t89 extends na {
    public final p99 c;

    public t89(int i, p99 p99Var) {
        super(i, false);
        this.c = p99Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t89.class == obj.getClass()) {
            t89 t89Var = (t89) obj;
            int i = this.a;
            int i2 = t89Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                p99 p99Var = this.c;
                return p99Var != null && p99Var.equals(t89Var.c);
            }
            if (i == i2) {
                return true;
            }
        }
        return false;
    }
}
