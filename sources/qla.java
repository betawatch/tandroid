// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class qla extends oc9 {
    public final /* synthetic */ gla a;
    public final /* synthetic */ hla b;
    public final /* synthetic */ eoa c;

    public qla(eoa eoaVar, gla glaVar, hla hlaVar) {
        this.c = eoaVar;
        this.a = glaVar;
        this.b = hlaVar;
    }

    @Override // oc9
    public final void a(RecyclerView recyclerView, int i) {
        this.c.e1 = i != 0;
    }

    @Override // oc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        eoa eoaVar = this.c;
        tna[] tnaVarArr = eoaVar.w1;
        hla hlaVar = this.b;
        gla glaVar = this.a;
        eoaVar.z(glaVar, (tb9) recyclerView, hlaVar);
        if (i2 != 0 && ((i4 = eoaVar.n0[0].F) == 0 || i4 == 5)) {
            tnaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = glaVar.F) == 0 || eoa.j0(i3))) {
            eoa.m1(glaVar, tnaVarArr, true);
        }
        glaVar.h.P0(true);
        if (glaVar.G != null) {
            glaVar.invalidate();
        }
    }
}
