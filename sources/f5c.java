// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class f5c extends yd3 {
    public Runnable F;
    public int G;
    public final /* synthetic */ r5c H;

    public f5c(r5c r5cVar) {
        this.H = r5cVar;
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
        e5c e5cVar = new e5c(this, (byte) 0);
        this.F = e5cVar;
        ol.d3(e5cVar);
    }

    @Override // yd3, xc9
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            ol.r(runnable);
        }
        e5c e5cVar = new e5c(this, (byte) 1);
        this.F = e5cVar;
        ol.d3(e5cVar);
    }

    @Override // yd3
    public final void z(pd9 pd9Var) {
        r5c r5cVar = this.H;
        o5c o5cVar = r5cVar.d1;
        if (o5cVar == pd9Var.a) {
            o5cVar.setTranslationX(0.0f);
            w4c w4cVar = r5cVar.P;
            if (w4cVar != null) {
                w4cVar.G.clear();
            }
            o5c o5cVar2 = r5cVar.d1;
            if (op8.A(o5cVar2)) {
                o5cVar2.setTopicIcon(o5cVar2.d5);
            }
            r5cVar.d1 = null;
        }
    }
}
