// default package

import j$.util.Objects;
import java.util.ArrayDeque;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class umd extends jv2 {
    public s4e d;
    public kw7 e;
    public i05 f;
    public final g95 h;

    public umd(g95 g95Var, qie qieVar) {
        super(qieVar);
        this.h = g95Var;
    }

    @Override // k95
    public final void C() {
        this.d.getClass();
        qie qieVar = (qie) this.a;
        s4e s4eVar = this.d;
        Objects.requireNonNull(s4eVar);
        qieVar.f(new lj3(s4eVar, (byte) 2), true);
    }

    @Override // jv2, k95
    public final void M(n95 n95Var) {
        ((qie) this.a).f(new dh1(this, n95Var, (byte) 5), true);
    }

    @Override // jv2
    public final synchronized void e() {
        s4e s4eVar = this.d;
        s4eVar.getClass();
        s4eVar.M0();
        super.e();
    }

    @Override // jv2
    public final int g() {
        int size;
        s4e s4eVar = this.d;
        s4eVar.getClass();
        synchronized (s4eVar) {
            size = ((ArrayDeque) s4eVar.f).size();
        }
        return size;
    }

    @Override // jv2
    public final void j(final int i, final long j) {
        final i05 i05Var = this.f;
        i05Var.getClass();
        this.e.getClass();
        ((qie) this.a).f(new pie() { // from class: tmd
            @Override // pie
            public final void run() {
                umd umdVar = umd.this;
                int i2 = i;
                i05 i05Var2 = i05Var;
                long j2 = j;
                bx4 bx4Var = i05Var2.a;
                n95 n95Var = new n95(i2, -1, bx4Var.A, bx4Var.B);
                s4e s4eVar = umdVar.d;
                s4eVar.getClass();
                s4eVar.s(n95Var, j2);
                int i3 = i05Var2.a.A;
                LinkedHashMap linkedHashMap = ie3.a;
                synchronized (ie3.class) {
                }
            }
        }, true);
    }

    @Override // jv2
    public final void n(i05 i05Var, boolean z) {
        this.f = i05Var;
    }

    @Override // jv2
    public final void p(kw7 kw7Var) {
        this.e = kw7Var;
    }

    @Override // jv2
    public final void q(gi3 gi3Var) {
        this.d = new s4e(this.h, gi3Var, (qie) this.a);
    }
}
