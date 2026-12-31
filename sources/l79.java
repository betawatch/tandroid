// default package

import java.io.Serializable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class l79 implements xo8, Serializable {
    public static final /* synthetic */ int c = 0;
    public final b63 a;
    public final b63 b;

    static {
        new l79(z53.d, z53.c);
    }

    public l79(b63 b63Var, b63 b63Var2) {
        this.a = b63Var;
        this.b = b63Var2;
        if (b63Var.compareTo(b63Var2) > 0 || b63Var == z53.c || b63Var2 == z53.d) {
            StringBuilder sb = new StringBuilder(16);
            b63Var.b(sb);
            sb.append("..");
            b63Var2.c(sb);
            qf6.j("Invalid range: ".concat(sb.toString()));
            throw null;
        }
    }

    public static l79 a(Long l, Long l2) {
        return new l79(new z53(l, (byte) 2), new a63(l2));
    }

    @Override // xo8
    public final boolean apply(Object obj) {
        Comparable comparable = (Comparable) obj;
        comparable.getClass();
        return this.a.e(comparable) && !this.b.e(comparable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l79)) {
            return false;
        }
        l79 l79Var = (l79) obj;
        return this.a.equals(l79Var.a) && this.b.equals(l79Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(16);
        this.a.b(sb);
        sb.append("..");
        this.b.c(sb);
        return sb.toString();
    }
}
