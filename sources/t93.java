// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class t93 {
    public final kg9 a;
    public final boolean b;

    public t93(kg9 kg9Var, boolean z) {
        this.a = kg9Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t93) {
            t93 t93Var = (t93) obj;
            if (t93Var.a.equals(this.a) && t93Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
