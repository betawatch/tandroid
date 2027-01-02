// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kc0 {
    public final lc0 a;
    public final nc0 b;
    public final mc0 c;

    public kc0(lc0 lc0Var, nc0 nc0Var, mc0 mc0Var) {
        this.a = lc0Var;
        this.b = nc0Var;
        this.c = mc0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kc0)) {
            return false;
        }
        kc0 kc0Var = (kc0) obj;
        return this.a.equals(kc0Var.a) && this.b.equals(kc0Var.b) && this.c.equals(kc0Var.c);
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        return "StaticSessionData{appData=" + this.a + ", osData=" + this.b + ", deviceData=" + this.c + "}";
    }
}
