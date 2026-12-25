// default package

import j$.util.Objects;
import java.util.ArrayDeque;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class s3c extends qv2 {
    public rlc d;
    public ow7 e;
    public n05 f;
    public final l95 h;

    public s3c(l95 l95Var, ozc ozcVar) {
        super(ozcVar);
        this.h = l95Var;
    }

    @Override // p95
    public final void J() {
        this.d.getClass();
        ozc ozcVar = (ozc) this.a;
        rlc rlcVar = this.d;
        Objects.requireNonNull(rlcVar);
        ozcVar.f(new tj3(rlcVar, (byte) 2), true);
    }

    @Override // qv2, p95
    public final void Y(s95 s95Var) {
        ((ozc) this.a).f(new ih1(this, s95Var, (byte) 5), true);
    }

    @Override // qv2
    public final synchronized void e() {
        rlc rlcVar = this.d;
        rlcVar.getClass();
        rlcVar.T0();
        super.e();
    }

    @Override // qv2
    public final int g() {
        int size;
        rlc rlcVar = this.d;
        rlcVar.getClass();
        synchronized (rlcVar) {
            size = ((ArrayDeque) rlcVar.f).size();
        }
        return size;
    }

    @Override // qv2
    public final void j(final int i, final long j) {
        final n05 n05Var = this.f;
        n05Var.getClass();
        this.e.getClass();
        ((ozc) this.a).f(new nzc() { // from class: r3c
            @Override // nzc
            public final void run() {
                s3c s3cVar = s3c.this;
                int i2 = i;
                n05 n05Var2 = n05Var;
                long j2 = j;
                gx4 gx4Var = n05Var2.a;
                s95 s95Var = new s95(i2, -1, gx4Var.A, gx4Var.B);
                rlc rlcVar = s3cVar.d;
                rlcVar.getClass();
                rlcVar.s(s95Var, j2);
                int i3 = n05Var2.a.A;
                LinkedHashMap linkedHashMap = pe3.a;
                synchronized (pe3.class) {
                }
            }
        }, true);
    }

    @Override // qv2
    public final void n(n05 n05Var, boolean z) {
        this.f = n05Var;
    }

    @Override // qv2
    public final void p(ow7 ow7Var) {
        this.e = ow7Var;
    }

    @Override // qv2
    public final void q(oi3 oi3Var) {
        this.d = new rlc(this.h, oi3Var, (ozc) this.a);
    }
}
