// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class aqa extends ug9 {
    public final /* synthetic */ qpa a;
    public final /* synthetic */ rpa b;
    public final /* synthetic */ qsa c;

    public aqa(qsa qsaVar, qpa qpaVar, rpa rpaVar) {
        this.c = qsaVar;
        this.a = qpaVar;
        this.b = rpaVar;
    }

    @Override // ug9
    public final void a(RecyclerView recyclerView, int i) {
        this.c.e1 = i != 0;
    }

    @Override // ug9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        qsa qsaVar = this.c;
        fsa[] fsaVarArr = qsaVar.w1;
        rpa rpaVar = this.b;
        qpa qpaVar = this.a;
        qsaVar.A(qpaVar, (dg9) recyclerView, rpaVar);
        if (i2 != 0 && ((i4 = qsaVar.n0[0].F) == 0 || i4 == 5)) {
            fsaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = qpaVar.F) == 0 || qsa.m0(i3))) {
            qsa.q1(qpaVar, fsaVarArr, true);
        }
        qpaVar.h.R0(true);
        if (qpaVar.G != null) {
            qpaVar.invalidate();
        }
    }
}
