// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bc6 extends sk7 {
    public final lhg l;
    public r46 m;
    public n41 n;

    public bc6(lhg lhgVar) {
        this.l = lhgVar;
        if (lhgVar.a == null) {
            lhgVar.a = this;
        } else {
            fce.b("There is already a listener registered");
            throw null;
        }
    }

    @Override // sk7
    public final void e() {
        lhg lhgVar = this.l;
        lhgVar.b = true;
        lhgVar.d = false;
        lhgVar.c = false;
        lhgVar.i.drainPermits();
        lhgVar.c();
    }

    @Override // sk7
    public final void f() {
        this.l.b = false;
    }

    @Override // sk7
    public final void h(yt7 yt7Var) {
        super.h(yt7Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        r46 r46Var = this.m;
        n41 n41Var = this.n;
        if (r46Var == null || n41Var == null) {
            return;
        }
        super.h(n41Var);
        d(r46Var, n41Var);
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
