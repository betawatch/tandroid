// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ooa extends pf9 {
    public final /* synthetic */ eoa a;
    public final /* synthetic */ foa b;
    public final /* synthetic */ era c;

    public ooa(era eraVar, eoa eoaVar, foa foaVar) {
        this.c = eraVar;
        this.a = eoaVar;
        this.b = foaVar;
    }

    @Override // pf9
    public final void a(RecyclerView recyclerView, int i) {
        this.c.e1 = i != 0;
    }

    @Override // pf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        era eraVar = this.c;
        tqa[] tqaVarArr = eraVar.w1;
        foa foaVar = this.b;
        eoa eoaVar = this.a;
        eraVar.A(eoaVar, (ye9) recyclerView, foaVar);
        if (i2 != 0 && ((i4 = eraVar.n0[0].F) == 0 || i4 == 5)) {
            tqaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = eoaVar.F) == 0 || era.m0(i3))) {
            era.q1(eoaVar, tqaVarArr, true);
        }
        eoaVar.h.Q0(true);
        if (eoaVar.G != null) {
            eoaVar.invalidate();
        }
    }
}
