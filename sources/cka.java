// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class cka extends hc9 {
    public final /* synthetic */ vja a;
    public final /* synthetic */ wja b;
    public final /* synthetic */ tla c;

    public cka(tla tlaVar, vja vjaVar, wja wjaVar) {
        this.c = tlaVar;
        this.a = vjaVar;
        this.b = wjaVar;
    }

    @Override // hc9
    public final void a(RecyclerView recyclerView, int i) {
        this.c.U0 = i != 0;
    }

    @Override // hc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        tla tlaVar = this.c;
        kla[] klaVarArr = tlaVar.i1;
        wja wjaVar = this.b;
        vja vjaVar = this.a;
        tlaVar.A(vjaVar, (rb9) recyclerView, wjaVar);
        if (i2 != 0 && ((i4 = tlaVar.b0[0].y) == 0 || i4 == 5)) {
            klaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = vjaVar.y) == 0 || tla.n0(i3))) {
            tla.t1(vjaVar, klaVarArr, true);
        }
        vjaVar.h.S0(true);
        if (vjaVar.H != null) {
            vjaVar.invalidate();
        }
    }
}
