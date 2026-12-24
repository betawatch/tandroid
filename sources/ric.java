// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ric {
    public final /* synthetic */ ajc a;
    public final /* synthetic */ djc b;

    public ric(djc djcVar, ajc ajcVar) {
        this.b = djcVar;
        this.a = ajcVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        djc djcVar = this.b;
        tic ticVar = djcVar.n;
        if (z) {
            gi9 adapter = ticVar.getAdapter();
            ugb ugbVar = djcVar.w;
            if (adapter == ugbVar) {
                return;
            } else {
                ticVar.setAdapter(ugbVar);
            }
        } else {
            gi9 adapter2 = ticVar.getAdapter();
            cjc cjcVar = djcVar.s;
            if (adapter2 == cjcVar) {
                return;
            } else {
                ticVar.setAdapter(cjcVar);
            }
        }
        if (ticVar.getAdapter().b() > 0) {
            djcVar.r.h1(0, bm.M(58.0f) + (-ticVar.getPaddingTop()) + djcVar.F, false);
        }
    }
}
