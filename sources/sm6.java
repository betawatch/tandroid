// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class sm6 extends tm6 implements cg6 {
    public final fg6 e;
    public final /* synthetic */ lx7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sm6(lx7 lx7Var, fg6 fg6Var, w68 w68Var) {
        super(lx7Var, w68Var);
        this.f = lx7Var;
        this.e = fg6Var;
    }

    @Override // cg6
    public final void b(fg6 fg6Var, vf6 vf6Var) {
        fg6 fg6Var2 = this.e;
        wf6 wf6Var = fg6Var2.m().b;
        if (wf6Var == wf6.a) {
            this.f.h(this.a);
            return;
        }
        wf6 wf6Var2 = null;
        while (wf6Var2 != wf6Var) {
            a(e());
            wf6Var2 = wf6Var;
            wf6Var = fg6Var2.m().b;
        }
    }

    @Override // tm6
    public final void c() {
        this.e.m().b(this);
    }

    @Override // tm6
    public final boolean d(fg6 fg6Var) {
        return this.e == fg6Var;
    }

    @Override // tm6
    public final boolean e() {
        return this.e.m().b.compareTo(wf6.d) >= 0;
    }
}
