// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class qla extends pc9 {
    public final /* synthetic */ gla a;
    public final /* synthetic */ hla b;
    public final /* synthetic */ foa c;

    public qla(foa foaVar, gla glaVar, hla hlaVar) {
        this.c = foaVar;
        this.a = glaVar;
        this.b = hlaVar;
    }

    @Override // pc9
    public final void a(RecyclerView recyclerView, int i) {
        this.c.e1 = i != 0;
    }

    @Override // pc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        foa foaVar = this.c;
        una[] unaVarArr = foaVar.w1;
        hla hlaVar = this.b;
        gla glaVar = this.a;
        foaVar.z(glaVar, (ub9) recyclerView, hlaVar);
        if (i2 != 0 && ((i4 = foaVar.n0[0].F) == 0 || i4 == 5)) {
            unaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = glaVar.F) == 0 || foa.j0(i3))) {
            foa.m1(glaVar, unaVarArr, true);
        }
        glaVar.h.P0(true);
        if (glaVar.G != null) {
            glaVar.invalidate();
        }
    }
}
