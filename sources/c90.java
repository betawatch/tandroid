// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class c90 extends bl2 {
    public final z80 a;

    public c90(z80 z80Var) {
        this.a = z80Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bl2)) {
            return false;
        }
        bl2 bl2Var = (bl2) obj;
        Object obj2 = al2.a;
        if (obj2.equals(obj2)) {
            return this.a.equals(((c90) bl2Var).a);
        }
        return false;
    }

    public final int hashCode() {
        return ((al2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + al2.a + ", androidClientInfo=" + this.a + "}";
    }
}
