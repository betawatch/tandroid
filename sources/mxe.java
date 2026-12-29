// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class mxe extends re3 {
    public Runnable F;
    public int G;
    public final /* synthetic */ xxe H;

    public mxe(xxe xxeVar) {
        this.H = xxeVar;
    }

    @Override // re3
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

    @Override // re3
    public final void N() {
        Runnable runnable = this.F;
        if (runnable != null) {
            nm.r(runnable);
            this.F = null;
        }
        lxe lxeVar = new lxe(this, (byte) 0);
        this.F = lxeVar;
        nm.h3(lxeVar);
    }

    @Override // re3, lh9
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            nm.r(runnable);
        }
        lxe lxeVar = new lxe(this, (byte) 1);
        this.F = lxeVar;
        nm.h3(lxeVar);
    }

    @Override // re3
    public final void z(ci9 ci9Var) {
        xxe xxeVar = this.H;
        uxe uxeVar = xxeVar.g1;
        if (uxeVar == ci9Var.a) {
            uxeVar.setTranslationX(0.0f);
            dxe dxeVar = xxeVar.S;
            if (dxeVar != null) {
                dxeVar.J.clear();
            }
            uxe uxeVar2 = xxeVar.g1;
            if (nu8.B(uxeVar2)) {
                uxeVar2.setTopicIcon(uxeVar2.g5);
            }
            xxeVar.g1 = null;
        }
    }
}
