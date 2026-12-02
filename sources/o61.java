// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class o61 extends ja {
    public final g61 c;

    public o61(int i, g61 g61Var) {
        super(i, false);
        this.c = g61Var;
    }

    public final boolean equals(Object obj) {
        g61 g61Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || o61.class != obj.getClass()) {
            return false;
        }
        o61 o61Var = (o61) obj;
        if (this.a != o61Var.a) {
            return false;
        }
        g61 g61Var2 = this.c;
        return g61Var2 == null || (g61Var = o61Var.c) == null || g61Var2.a == g61Var.a;
    }
}
