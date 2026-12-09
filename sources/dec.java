// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class dec {
    public final /* synthetic */ mec a;
    public final /* synthetic */ pec b;

    public dec(pec pecVar, mec mecVar) {
        this.b = pecVar;
        this.a = mecVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        pec pecVar = this.b;
        fec fecVar = pecVar.n;
        if (z) {
            mf9 adapter = fecVar.getAdapter();
            mdb mdbVar = pecVar.w;
            if (adapter == mdbVar) {
                return;
            } else {
                fecVar.setAdapter(mdbVar);
            }
        } else {
            mf9 adapter2 = fecVar.getAdapter();
            oec oecVar = pecVar.s;
            if (adapter2 == oecVar) {
                return;
            } else {
                fecVar.setAdapter(oecVar);
            }
        }
        if (fecVar.getAdapter().b() > 0) {
            pecVar.r.h1(0, bm.M(58.0f) + (-fecVar.getPaddingTop()) + pecVar.F, false);
        }
    }
}
