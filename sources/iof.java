// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class iof extends aof {
    public final me9 a;

    public iof(me9 me9Var) {
        this.a = me9Var;
    }

    @Override // aof
    public final Object a() {
        return this.a;
    }

    @Override // aof
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof iof) {
            return this.a.equals(((iof) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return cz6.n("Optional.of(", this.a.toString(), ")");
    }
}
