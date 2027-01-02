// default package

import j$.util.Objects;
import java.util.ArrayDeque;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sre extends kq2 {
    public hm6 d;
    public fk7 e;
    public as4 f;
    public final q05 h;

    public sre(q05 q05Var, pmf pmfVar) {
        super(pmfVar);
        this.h = q05Var;
    }

    @Override // kq2
    public final synchronized void e() {
        hm6 hm6Var = this.d;
        hm6Var.getClass();
        hm6Var.N();
        super.e();
    }

    @Override // kq2
    public final int g() {
        int size;
        hm6 hm6Var = this.d;
        hm6Var.getClass();
        synchronized (hm6Var) {
            size = ((ArrayDeque) hm6Var.f).size();
        }
        return size;
    }

    @Override // u05
    public final void j() {
        this.d.getClass();
        pmf pmfVar = (pmf) this.a;
        hm6 hm6Var = this.d;
        Objects.requireNonNull(hm6Var);
        pmfVar.f(new xd3(hm6Var, (byte) 2), true);
    }

    @Override // kq2
    public final void k(final int i, final long j) {
        final as4 as4Var = this.f;
        as4Var.getClass();
        this.e.getClass();
        ((pmf) this.a).f(new omf() { // from class: rre
            @Override // omf
            public final void run() {
                sre sreVar = sre.this;
                int i2 = i;
                as4 as4Var2 = as4Var;
                long j2 = j;
                wo4 wo4Var = as4Var2.a;
                x05 x05Var = new x05(i2, -1, wo4Var.A, wo4Var.B);
                hm6 hm6Var = sreVar.d;
                hm6Var.getClass();
                hm6Var.E(x05Var, j2);
                int i3 = as4Var2.a.A;
                LinkedHashMap linkedHashMap = t83.a;
                synchronized (t83.class) {
                }
            }
        }, true);
    }

    @Override // kq2
    public final void o(as4 as4Var, boolean z) {
        this.f = as4Var;
    }

    @Override // kq2
    public final void q(fk7 fk7Var) {
        this.e = fk7Var;
    }

    @Override // kq2
    public final void r(sc3 sc3Var) {
        this.d = new hm6(this.h, sc3Var, (pmf) this.a);
    }

    @Override // kq2, u05
    public final void y(x05 x05Var) {
        ((pmf) this.a).f(new bf1(this, x05Var, (byte) 5), true);
    }
}
