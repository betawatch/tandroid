// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class m4c extends fd3 {
    public Runnable F;
    public int G;
    public final /* synthetic */ y4c H;

    public m4c(y4c y4cVar) {
        this.H = y4cVar;
    }

    @Override // fd3
    public final void F() {
        if (this.G == -1) {
            this.G = this.H.getNotificationCenter().p(null, this.G, false);
            Runnable runnable = this.F;
            if (runnable != null) {
                gl.r(runnable);
                this.F = null;
            }
        }
    }

    @Override // fd3
    public final void N() {
        Runnable runnable = this.F;
        if (runnable != null) {
            gl.r(runnable);
            this.F = null;
        }
        l4c l4cVar = new l4c(this, (byte) 0);
        this.F = l4cVar;
        gl.d3(l4cVar);
    }

    @Override // fd3, hc9
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            gl.r(runnable);
        }
        l4c l4cVar = new l4c(this, (byte) 1);
        this.F = l4cVar;
        gl.d3(l4cVar);
    }

    @Override // fd3
    public final void z(zc9 zc9Var) {
        y4c y4cVar = this.H;
        v4c v4cVar = y4cVar.d1;
        if (v4cVar == zc9Var.a) {
            v4cVar.setTranslationX(0.0f);
            d4c d4cVar = y4cVar.P;
            if (d4cVar != null) {
                d4cVar.G.clear();
            }
            v4c v4cVar2 = y4cVar.d1;
            if (zo8.A(v4cVar2)) {
                v4cVar2.setTopicIcon(v4cVar2.d5);
            }
            y4cVar.d1 = null;
        }
    }
}
