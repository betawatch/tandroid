// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class g71 extends ma {
    public final y61 c;

    public g71(int i, y61 y61Var) {
        super(i, false);
        this.c = y61Var;
    }

    public final boolean equals(Object obj) {
        y61 y61Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || g71.class != obj.getClass()) {
            return false;
        }
        g71 g71Var = (g71) obj;
        if (this.a != g71Var.a) {
            return false;
        }
        y61 y61Var2 = this.c;
        return y61Var2 == null || (y61Var = g71Var.c) == null || y61Var2.a == y61Var.a;
    }
}
