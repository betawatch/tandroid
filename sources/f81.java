// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class f81 extends na {
    public final x71 c;

    public f81(int i, x71 x71Var) {
        super(i, false);
        this.c = x71Var;
    }

    public final boolean equals(Object obj) {
        x71 x71Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || f81.class != obj.getClass()) {
            return false;
        }
        f81 f81Var = (f81) obj;
        if (this.a != f81Var.a) {
            return false;
        }
        x71 x71Var2 = this.c;
        return x71Var2 == null || (x71Var = f81Var.c) == null || x71Var2.a == x71Var.a;
    }
}
