// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class i2c extends hd3 {
    public Runnable F;
    public int G;
    public final /* synthetic */ u2c H;

    public i2c(u2c u2cVar) {
        this.H = u2cVar;
    }

    @Override // hd3
    public final void F() {
        if (this.G == -1) {
            this.G = this.H.getNotificationCenter().p(null, this.G, false);
            Runnable runnable = this.F;
            if (runnable != null) {
                hm.r(runnable);
                this.F = null;
            }
        }
    }

    @Override // hd3
    public final void N() {
        Runnable runnable = this.F;
        if (runnable != null) {
            hm.r(runnable);
            this.F = null;
        }
        h2c h2cVar = new h2c(this, (byte) 0);
        this.F = h2cVar;
        hm.c3(h2cVar);
    }

    @Override // hd3, fa9
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            hm.r(runnable);
        }
        h2c h2cVar = new h2c(this, (byte) 1);
        this.F = h2cVar;
        hm.c3(h2cVar);
    }

    @Override // hd3
    public final void z(xa9 xa9Var) {
        u2c u2cVar = this.H;
        r2c r2cVar = u2cVar.d1;
        if (r2cVar == xa9Var.a) {
            r2cVar.setTranslationX(0.0f);
            z1c z1cVar = u2cVar.P;
            if (z1cVar != null) {
                z1cVar.G.clear();
            }
            r2c r2cVar2 = u2cVar.d1;
            if (um8.A(r2cVar2)) {
                r2cVar2.setTopicIcon(r2cVar2.d5);
            }
            u2cVar.d1 = null;
        }
    }
}
