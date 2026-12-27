// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rn6 extends xw7 {
    public final kef l;
    public dg6 m;
    public g61 n;

    public rn6(kef kefVar) {
        this.l = kefVar;
        if (kefVar.a == null) {
            kefVar.a = this;
        } else {
            ujd.b("There is already a listener registered");
            throw null;
        }
    }

    @Override // xw7
    public final void e() {
        kef kefVar = this.l;
        kefVar.b = true;
        kefVar.d = false;
        kefVar.c = false;
        kefVar.i.drainPermits();
        kefVar.c();
    }

    @Override // xw7
    public final void f() {
        this.l.b = false;
    }

    @Override // xw7
    public final void h(i68 i68Var) {
        super.h(i68Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        dg6 dg6Var = this.m;
        g61 g61Var = this.n;
        if (dg6Var == null || g61Var == null) {
            return;
        }
        super.h(g61Var);
        d(dg6Var, g61Var);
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
