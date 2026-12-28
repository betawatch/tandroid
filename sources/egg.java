// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class egg extends vfg {
    public final m69 a;

    public egg(m69 m69Var) {
        this.a = m69Var;
    }

    @Override // vfg
    public final Object a() {
        return this.a;
    }

    @Override // vfg
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof egg) {
            return this.a.equals(((egg) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return ss6.o("Optional.of(", this.a.toString(), ")");
    }
}
