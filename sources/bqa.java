// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class bqa extends vg9 {
    public final /* synthetic */ rpa a;
    public final /* synthetic */ spa b;
    public final /* synthetic */ rsa c;

    public bqa(rsa rsaVar, rpa rpaVar, spa spaVar) {
        this.c = rsaVar;
        this.a = rpaVar;
        this.b = spaVar;
    }

    @Override // vg9
    public final void a(RecyclerView recyclerView, int i) {
        this.c.e1 = i != 0;
    }

    @Override // vg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        rsa rsaVar = this.c;
        gsa[] gsaVarArr = rsaVar.w1;
        spa spaVar = this.b;
        rpa rpaVar = this.a;
        rsaVar.A(rpaVar, (eg9) recyclerView, spaVar);
        if (i2 != 0 && ((i4 = rsaVar.n0[0].F) == 0 || i4 == 5)) {
            gsaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = rpaVar.F) == 0 || rsa.m0(i3))) {
            rsa.q1(rpaVar, gsaVarArr, true);
        }
        rpaVar.h.R0(true);
        if (rpaVar.G != null) {
            rpaVar.invalidate();
        }
    }
}
