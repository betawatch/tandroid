// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class dqa extends xg9 {
    public final /* synthetic */ tpa a;
    public final /* synthetic */ upa b;
    public final /* synthetic */ tsa c;

    public dqa(tsa tsaVar, tpa tpaVar, upa upaVar) {
        this.c = tsaVar;
        this.a = tpaVar;
        this.b = upaVar;
    }

    @Override // xg9
    public final void a(RecyclerView recyclerView, int i) {
        this.c.e1 = i != 0;
    }

    @Override // xg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        tsa tsaVar = this.c;
        isa[] isaVarArr = tsaVar.w1;
        upa upaVar = this.b;
        tpa tpaVar = this.a;
        tsaVar.A(tpaVar, (gg9) recyclerView, upaVar);
        if (i2 != 0 && ((i4 = tsaVar.n0[0].F) == 0 || i4 == 5)) {
            isaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = tpaVar.F) == 0 || tsa.m0(i3))) {
            tsa.q1(tpaVar, isaVarArr, true);
        }
        tpaVar.h.R0(true);
        if (tpaVar.G != null) {
            tpaVar.invalidate();
        }
    }
}
