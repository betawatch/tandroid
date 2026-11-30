// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class m79 extends ka {
    public final k89 c;

    public m79(int i, k89 k89Var) {
        super(i, false);
        this.c = k89Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m79.class == obj.getClass()) {
            m79 m79Var = (m79) obj;
            int i = this.a;
            int i2 = m79Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                k89 k89Var = this.c;
                return k89Var != null && k89Var.equals(m79Var.c);
            }
            if (i == i2) {
                return true;
            }
        }
        return false;
    }
}
