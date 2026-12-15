// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class hg6 extends ig6 implements s96 {
    public final v96 e;
    public final /* synthetic */ zp7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hg6(zp7 zp7Var, v96 v96Var, fz7 fz7Var) {
        super(zp7Var, fz7Var);
        this.f = zp7Var;
        this.e = v96Var;
    }

    @Override // s96
    public final void b(v96 v96Var, l96 l96Var) {
        v96 v96Var2 = this.e;
        m96 m96Var = v96Var2.m().b;
        if (m96Var == m96.a) {
            this.f.h(this.a);
            return;
        }
        m96 m96Var2 = null;
        while (m96Var2 != m96Var) {
            a(e());
            m96Var2 = m96Var;
            m96Var = v96Var2.m().b;
        }
    }

    @Override // ig6
    public final void c() {
        this.e.m().b(this);
    }

    @Override // ig6
    public final boolean d(v96 v96Var) {
        return this.e == v96Var;
    }

    @Override // ig6
    public final boolean e() {
        return this.e.m().b.compareTo(m96.d) >= 0;
    }
}
