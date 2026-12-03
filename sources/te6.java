// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class te6 extends sn7 {
    public final efd l;
    public g76 m;
    public m41 n;

    public te6(efd efdVar) {
        this.l = efdVar;
        if (efdVar.a == null) {
            efdVar.a = this;
        } else {
            knb.g("There is already a listener registered");
            throw null;
        }
    }

    @Override // sn7
    public final void e() {
        efd efdVar = this.l;
        efdVar.b = true;
        efdVar.d = false;
        efdVar.c = false;
        efdVar.i.drainPermits();
        efdVar.c();
    }

    @Override // sn7
    public final void f() {
        this.l.b = false;
    }

    @Override // sn7
    public final void h(aw7 aw7Var) {
        super.h(aw7Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        g76 g76Var = this.m;
        m41 m41Var = this.n;
        if (g76Var == null || m41Var == null) {
            return;
        }
        super.h(m41Var);
        d(g76Var, m41Var);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("LoaderInfo{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" #0 : ");
        Class<?> cls = this.l.getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append("}}");
        return sb.toString();
    }
}
