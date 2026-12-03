// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class e5c extends yd3 {
    public Runnable F;
    public int G;
    public final /* synthetic */ q5c H;

    public e5c(q5c q5cVar) {
        this.H = q5cVar;
    }

    @Override // yd3
    public final void F() {
        if (this.G == -1) {
            this.G = this.H.getNotificationCenter().p(null, this.G, false);
            Runnable runnable = this.F;
            if (runnable != null) {
                ol.r(runnable);
                this.F = null;
            }
        }
    }

    @Override // yd3
    public final void N() {
        Runnable runnable = this.F;
        if (runnable != null) {
            ol.r(runnable);
            this.F = null;
        }
        d5c d5cVar = new d5c(this, (byte) 0);
        this.F = d5cVar;
        ol.d3(d5cVar);
    }

    @Override // yd3, wc9
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            ol.r(runnable);
        }
        d5c d5cVar = new d5c(this, (byte) 1);
        this.F = d5cVar;
        ol.d3(d5cVar);
    }

    @Override // yd3
    public final void z(od9 od9Var) {
        q5c q5cVar = this.H;
        n5c n5cVar = q5cVar.d1;
        if (n5cVar == od9Var.a) {
            n5cVar.setTranslationX(0.0f);
            v4c v4cVar = q5cVar.P;
            if (v4cVar != null) {
                v4cVar.G.clear();
            }
            n5c n5cVar2 = q5cVar.d1;
            if (np8.A(n5cVar2)) {
                n5cVar2.setTopicIcon(n5cVar2.d5);
            }
            q5cVar.d1 = null;
        }
    }
}
