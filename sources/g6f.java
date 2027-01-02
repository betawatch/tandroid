// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class g6f extends wb3 {
    public Runnable F;
    public int G;
    public final /* synthetic */ n6f H;

    public g6f(n6f n6fVar) {
        this.H = n6fVar;
    }

    @Override // wb3
    public final void F() {
        if (this.G == -1) {
            this.G = this.H.getNotificationCenter().p(null, this.G, false);
            Runnable runnable = this.F;
            if (runnable != null) {
                pm.r(runnable);
                this.F = null;
            }
        }
    }

    @Override // wb3
    public final void N() {
        Runnable runnable = this.F;
        if (runnable != null) {
            pm.r(runnable);
            this.F = null;
        }
        f6f f6fVar = new f6f(this, (byte) 0);
        this.F = f6fVar;
        pm.h3(f6fVar);
    }

    @Override // wb3, i89
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            pm.r(runnable);
        }
        f6f f6fVar = new f6f(this, (byte) 1);
        this.F = f6fVar;
        pm.h3(f6fVar);
    }

    @Override // wb3
    public final void z(z89 z89Var) {
        n6f n6fVar = this.H;
        l6f l6fVar = n6fVar.g1;
        if (l6fVar == z89Var.a) {
            l6fVar.setTranslationX(0.0f);
            z5f z5fVar = n6fVar.S;
            if (z5fVar != null) {
                z5fVar.J.clear();
            }
            l6f l6fVar2 = n6fVar.g1;
            if (qm8.B(l6fVar2)) {
                l6fVar2.setTopicIcon(l6fVar2.g5);
            }
            n6fVar.g1 = null;
        }
    }
}
