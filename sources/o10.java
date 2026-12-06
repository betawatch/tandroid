// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class o10 {
    public static final o10 d = new n10().a();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public o10(n10 n10Var) {
        this.a = n10Var.a;
        this.b = n10Var.b;
        this.c = n10Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o10.class != obj.getClass()) {
            return false;
        }
        o10 o10Var = (o10) obj;
        return this.a == o10Var.a && this.b == o10Var.b && this.c == o10Var.c;
    }

    public final int hashCode() {
        return ((this.a ? 1 : 0) << 2) + ((this.b ? 1 : 0) << 1) + (this.c ? 1 : 0);
    }
}
