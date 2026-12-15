// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class i90 extends rl2 {
    public final f90 a;

    public i90(f90 f90Var) {
        this.a = f90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rl2)) {
            return false;
        }
        rl2 rl2Var = (rl2) obj;
        Object obj2 = ql2.a;
        if (obj2.equals(obj2)) {
            return this.a.equals(((i90) rl2Var).a);
        }
        return false;
    }

    public final int hashCode() {
        return ((ql2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + ql2.a + ", androidClientInfo=" + this.a + "}";
    }
}
