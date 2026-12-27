// default package

import j$.util.Objects;
import java.util.ArrayDeque;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class dod extends kv2 {
    public wx6 d;
    public yw7 e;
    public j05 f;
    public final h95 h;

    public dod(h95 h95Var, fke fkeVar) {
        super(fkeVar);
        this.h = h95Var;
    }

    @Override // l95
    public final void C() {
        this.d.getClass();
        fke fkeVar = (fke) this.a;
        wx6 wx6Var = this.d;
        Objects.requireNonNull(wx6Var);
        fkeVar.f(new mj3(wx6Var, (byte) 2), true);
    }

    @Override // kv2, l95
    public final void M(o95 o95Var) {
        ((fke) this.a).f(new eh1(this, o95Var, (byte) 5), true);
    }

    @Override // kv2
    public final synchronized void e() {
        wx6 wx6Var = this.d;
        wx6Var.getClass();
        wx6Var.N0();
        super.e();
    }

    @Override // kv2
    public final int g() {
        int size;
        wx6 wx6Var = this.d;
        wx6Var.getClass();
        synchronized (wx6Var) {
            size = ((ArrayDeque) wx6Var.f).size();
        }
        return size;
    }

    @Override // kv2
    public final void j(final int i, final long j) {
        final j05 j05Var = this.f;
        j05Var.getClass();
        this.e.getClass();
        ((fke) this.a).f(new eke() { // from class: cod
            @Override // eke
            public final void run() {
                dod dodVar = dod.this;
                int i2 = i;
                j05 j05Var2 = j05Var;
                long j2 = j;
                cx4 cx4Var = j05Var2.a;
                o95 o95Var = new o95(i2, -1, cx4Var.A, cx4Var.B);
                wx6 wx6Var = dodVar.d;
                wx6Var.getClass();
                wx6Var.v(o95Var, j2);
                int i3 = j05Var2.a.A;
                LinkedHashMap linkedHashMap = je3.a;
                synchronized (je3.class) {
                }
            }
        }, true);
    }

    @Override // kv2
    public final void n(j05 j05Var, boolean z) {
        this.f = j05Var;
    }

    @Override // kv2
    public final void p(yw7 yw7Var) {
        this.e = yw7Var;
    }

    @Override // kv2
    public final void q(hi3 hi3Var) {
        this.d = new wx6(this.h, hi3Var, (fke) this.a);
    }
}
