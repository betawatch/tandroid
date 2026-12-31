// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class de6 extends hn7 {
    public final qhg l;
    public w66 m;
    public t41 n;

    public de6(qhg qhgVar) {
        this.l = qhgVar;
        if (qhgVar.a == null) {
            qhgVar.a = this;
        } else {
            une.b("There is already a listener registered");
            throw null;
        }
    }

    @Override // hn7
    public final void e() {
        qhg qhgVar = this.l;
        qhgVar.b = true;
        qhgVar.d = false;
        qhgVar.c = false;
        qhgVar.i.drainPermits();
        qhgVar.c();
    }

    @Override // hn7
    public final void f() {
        this.l.b = false;
    }

    @Override // hn7
    public final void h(ow7 ow7Var) {
        super.h(ow7Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        w66 w66Var = this.m;
        t41 t41Var = this.n;
        if (w66Var == null || t41Var == null) {
            return;
        }
        super.h(t41Var);
        d(w66Var, t41Var);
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
