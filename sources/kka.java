// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class kka extends kb9 {
    public final /* synthetic */ aka a;
    public final /* synthetic */ bka b;
    public final /* synthetic */ yma c;

    public kka(yma ymaVar, aka akaVar, bka bkaVar) {
        this.c = ymaVar;
        this.a = akaVar;
        this.b = bkaVar;
    }

    @Override // kb9
    public final void a(RecyclerView recyclerView, int i) {
        this.c.e1 = i != 0;
    }

    @Override // kb9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        yma ymaVar = this.c;
        nma[] nmaVarArr = ymaVar.w1;
        bka bkaVar = this.b;
        aka akaVar = this.a;
        ymaVar.z(akaVar, (ra9) recyclerView, bkaVar);
        if (i2 != 0 && ((i4 = ymaVar.n0[0].F) == 0 || i4 == 5)) {
            nmaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = akaVar.F) == 0 || yma.j0(i3))) {
            yma.m1(akaVar, nmaVarArr, true);
        }
        akaVar.h.O0(true);
        if (akaVar.G != null) {
            akaVar.invalidate();
        }
    }
}
