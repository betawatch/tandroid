// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ema extends ed9 {
    public final /* synthetic */ ula a;
    public final /* synthetic */ vla b;
    public final /* synthetic */ toa c;

    public ema(toa toaVar, ula ulaVar, vla vlaVar) {
        this.c = toaVar;
        this.a = ulaVar;
        this.b = vlaVar;
    }

    @Override // ed9
    public final void a(RecyclerView recyclerView, int i) {
        this.c.e1 = i != 0;
    }

    @Override // ed9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        toa toaVar = this.c;
        ioa[] ioaVarArr = toaVar.w1;
        vla vlaVar = this.b;
        ula ulaVar = this.a;
        toaVar.z(ulaVar, (lc9) recyclerView, vlaVar);
        if (i2 != 0 && ((i4 = toaVar.n0[0].F) == 0 || i4 == 5)) {
            ioaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = ulaVar.F) == 0 || toa.j0(i3))) {
            toa.m1(ulaVar, ioaVarArr, true);
        }
        ulaVar.h.P0(true);
        if (ulaVar.G != null) {
            ulaVar.invalidate();
        }
    }
}
