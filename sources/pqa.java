// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pqa extends sh9 {
    public final /* synthetic */ hqa a;
    public final /* synthetic */ iqa b;
    public final /* synthetic */ nsa c;

    public pqa(nsa nsaVar, hqa hqaVar, iqa iqaVar) {
        this.c = nsaVar;
        this.a = hqaVar;
        this.b = iqaVar;
    }

    @Override // sh9
    public final void a(RecyclerView recyclerView, int i) {
        this.c.U0 = i != 0;
    }

    @Override // sh9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        nsa nsaVar = this.c;
        dsa[] dsaVarArr = nsaVar.i1;
        iqa iqaVar = this.b;
        hqa hqaVar = this.a;
        nsaVar.A(hqaVar, (ch9) recyclerView, iqaVar);
        if (i2 != 0 && ((i4 = nsaVar.b0[0].y) == 0 || i4 == 5)) {
            dsaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = hqaVar.y) == 0 || nsa.n0(i3))) {
            nsa.t1(hqaVar, dsaVarArr, true);
        }
        hqaVar.h.S0(true);
        if (hqaVar.H != null) {
            hqaVar.invalidate();
        }
    }
}
