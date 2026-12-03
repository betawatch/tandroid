// default package

import java.io.IOException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class e83 implements ke6 {
    public final /* synthetic */ h83 a;

    public /* synthetic */ e83(h83 h83Var) {
        this.a = h83Var;
    }

    public final void a() {
        long j;
        h83 h83Var = this.a;
        synchronized (pod.b) {
            j = pod.c ? pod.d : -9223372036854775807L;
        }
        h83Var.N = j;
        h83Var.z(true);
    }

    @Override // ke6
    public final le6 c2(ne6 ne6Var, long j, long j2, IOException iOException, int i) {
        h38 h38Var = (h38) ne6Var;
        h83 h83Var = this.a;
        wp wpVar = h83Var.r;
        he6 he6Var = new he6(h38Var.a, h38Var.b, j);
        t7b t7bVar = h38Var.d;
        he6Var.d = t7bVar.c;
        he6Var.e = t7bVar.d;
        he6Var.f = j2;
        he6Var.g = t7bVar.b;
        wpVar.s(new ie6(he6Var), h38Var.c, iOException, true);
        h83Var.n.getClass();
        h83Var.y(iOException);
        return n17.y;
    }

    @Override // ke6
    public final void f0(ne6 ne6Var, long j, long j2) {
        h38 h38Var = (h38) ne6Var;
        h83 h83Var = this.a;
        he6 he6Var = new he6(h38Var.a, h38Var.b, j);
        t7b t7bVar = h38Var.d;
        he6Var.d = t7bVar.c;
        he6Var.e = t7bVar.d;
        he6Var.f = j2;
        he6Var.g = t7bVar.b;
        ie6 ie6Var = new ie6(he6Var);
        h83Var.n.getClass();
        h83Var.r.p(ie6Var, h38Var.c);
        h83Var.N = ((Long) h38Var.f).longValue() - j;
        h83Var.z(true);
    }

    @Override // ke6
    public final void w(ne6 ne6Var, long j, long j2, boolean z) {
        this.a.x((h38) ne6Var, j, j2);
    }

    @Override // ke6
    public final void R0(ne6 ne6Var, long j, long j2, int i) {
    }
}
