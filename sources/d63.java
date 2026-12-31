// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class d63 {
    public final k59 a;
    public final boolean b;

    public d63(k59 k59Var, boolean z) {
        this.a = k59Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d63) {
            d63 d63Var = (d63) obj;
            if (d63Var.a.equals(this.a) && d63Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
