// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class a7c extends ee3 {
    public Runnable F;
    public int G;
    public final /* synthetic */ l7c H;

    public a7c(l7c l7cVar) {
        this.H = l7cVar;
    }

    @Override // ee3
    public final void F() {
        if (this.G == -1) {
            this.G = this.H.getNotificationCenter().p(null, this.G, false);
            Runnable runnable = this.F;
            if (runnable != null) {
                ul.r(runnable);
                this.F = null;
            }
        }
    }

    @Override // ee3
    public final void N() {
        Runnable runnable = this.F;
        if (runnable != null) {
            ul.r(runnable);
            this.F = null;
        }
        z6c z6cVar = new z6c(this, (byte) 0);
        this.F = z6cVar;
        ul.e3(z6cVar);
    }

    @Override // ee3, ne9
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            ul.r(runnable);
        }
        z6c z6cVar = new z6c(this, (byte) 1);
        this.F = z6cVar;
        ul.e3(z6cVar);
    }

    @Override // ee3
    public final void z(ef9 ef9Var) {
        l7c l7cVar = this.H;
        i7c i7cVar = l7cVar.d1;
        if (i7cVar == ef9Var.a) {
            i7cVar.setTranslationX(0.0f);
            r6c r6cVar = l7cVar.P;
            if (r6cVar != null) {
                r6cVar.G.clear();
            }
            i7c i7cVar2 = l7cVar.d1;
            if (er8.A(i7cVar2)) {
                i7cVar2.setTopicIcon(i7cVar2.c5);
            }
            l7cVar.d1 = null;
        }
    }
}
