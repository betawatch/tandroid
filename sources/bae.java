// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bae {
    public final /* synthetic */ kae a;
    public final /* synthetic */ nae b;

    public bae(nae naeVar, kae kaeVar) {
        this.b = naeVar;
        this.a = kaeVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        nae naeVar = this.b;
        dae daeVar = naeVar.n;
        if (z) {
            to9 adapter = daeVar.getAdapter();
            iob iobVar = naeVar.w;
            if (adapter == iobVar) {
                return;
            } else {
                daeVar.setAdapter(iobVar);
            }
        } else {
            to9 adapter2 = daeVar.getAdapter();
            mae maeVar = naeVar.s;
            if (adapter2 == maeVar) {
                return;
            } else {
                daeVar.setAdapter(maeVar);
            }
        }
        if (daeVar.getAdapter().b() > 0) {
            naeVar.r.h1(0, an.M(58.0f) + (-daeVar.getPaddingTop()) + naeVar.I, false);
        }
    }
}
