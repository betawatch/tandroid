// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jue extends qe3 {
    public Runnable F;
    public int G;
    public final /* synthetic */ uue H;

    public jue(uue uueVar) {
        this.H = uueVar;
    }

    @Override // qe3
    public final void F() {
        if (this.G == -1) {
            this.G = this.H.getNotificationCenter().p(null, this.G, false);
            Runnable runnable = this.F;
            if (runnable != null) {
                nm.r(runnable);
                this.F = null;
            }
        }
    }

    @Override // qe3
    public final void N() {
        Runnable runnable = this.F;
        if (runnable != null) {
            nm.r(runnable);
            this.F = null;
        }
        iue iueVar = new iue(this, (byte) 0);
        this.F = iueVar;
        nm.h3(iueVar);
    }

    @Override // qe3, tf9
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            nm.r(runnable);
        }
        iue iueVar = new iue(this, (byte) 1);
        this.F = iueVar;
        nm.h3(iueVar);
    }

    @Override // qe3
    public final void z(kg9 kg9Var) {
        uue uueVar = this.H;
        rue rueVar = uueVar.g1;
        if (rueVar == kg9Var.a) {
            rueVar.setTranslationX(0.0f);
            aue aueVar = uueVar.S;
            if (aueVar != null) {
                aueVar.J.clear();
            }
            rue rueVar2 = uueVar.g1;
            if (vs8.B(rueVar2)) {
                rueVar2.setTopicIcon(rueVar2.g5);
            }
            uueVar.g1 = null;
        }
    }
}
