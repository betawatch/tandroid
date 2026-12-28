// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class nh6 extends hq7 {
    public final h6g l;
    public da6 m;
    public e51 n;

    public nh6(h6g h6gVar) {
        this.l = h6gVar;
        if (h6gVar.a == null) {
            h6gVar.a = this;
        } else {
            vce.b("There is already a listener registered");
            throw null;
        }
    }

    @Override // hq7
    public final void e() {
        h6g h6gVar = this.l;
        h6gVar.b = true;
        h6gVar.d = false;
        h6gVar.c = false;
        h6gVar.i.drainPermits();
        h6gVar.c();
    }

    @Override // hq7
    public final void f() {
        this.l.b = false;
    }

    @Override // hq7
    public final void h(pz7 pz7Var) {
        super.h(pz7Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        da6 da6Var = this.m;
        e51 e51Var = this.n;
        if (da6Var == null || e51Var == null) {
            return;
        }
        super.h(e51Var);
        d(da6Var, e51Var);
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
