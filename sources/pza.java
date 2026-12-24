// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pza extends lp9 {
    public final /* synthetic */ hza a;
    public final /* synthetic */ iza b;
    public final /* synthetic */ a2b c;

    public pza(a2b a2bVar, hza hzaVar, iza izaVar) {
        this.c = a2bVar;
        this.a = hzaVar;
        this.b = izaVar;
    }

    @Override // lp9
    public final void a(RecyclerView recyclerView, int i) {
        this.c.U0 = i != 0;
    }

    @Override // lp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        a2b a2bVar = this.c;
        p1b[] p1bVarArr = a2bVar.i1;
        iza izaVar = this.b;
        hza hzaVar = this.a;
        a2bVar.A(hzaVar, (uo9) recyclerView, izaVar);
        if (i2 != 0 && ((i4 = a2bVar.b0[0].y) == 0 || i4 == 5)) {
            p1bVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = hzaVar.y) == 0 || a2b.m0(i3))) {
            a2b.s1(hzaVar, p1bVarArr, true);
        }
        hzaVar.h.S0(true);
        if (hzaVar.H != null) {
            hzaVar.invalidate();
        }
    }
}
