// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class gma extends fd9 {
    public final /* synthetic */ wla a;
    public final /* synthetic */ xla b;
    public final /* synthetic */ uoa c;

    public gma(uoa uoaVar, wla wlaVar, xla xlaVar) {
        this.c = uoaVar;
        this.a = wlaVar;
        this.b = xlaVar;
    }

    @Override // fd9
    public final void a(RecyclerView recyclerView, int i) {
        this.c.e1 = i != 0;
    }

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        uoa uoaVar = this.c;
        joa[] joaVarArr = uoaVar.w1;
        xla xlaVar = this.b;
        wla wlaVar = this.a;
        uoaVar.A(wlaVar, (mc9) recyclerView, xlaVar);
        if (i2 != 0 && ((i4 = uoaVar.n0[0].F) == 0 || i4 == 5)) {
            joaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = wlaVar.F) == 0 || uoa.m0(i3))) {
            uoa.q1(wlaVar, joaVarArr, true);
        }
        wlaVar.h.P0(true);
        if (wlaVar.G != null) {
            wlaVar.invalidate();
        }
    }
}
