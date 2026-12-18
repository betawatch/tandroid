// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class aic extends pg3 {
    public Runnable F;
    public int G;
    public final /* synthetic */ lic H;

    public aic(lic licVar) {
        this.H = licVar;
    }

    @Override // pg3
    public final void F() {
        if (this.G == -1) {
            this.G = this.H.getNotificationCenter().p(null, this.G, false);
            Runnable runnable = this.F;
            if (runnable != null) {
                cm.r(runnable);
                this.F = null;
            }
        }
    }

    @Override // pg3
    public final void N() {
        Runnable runnable = this.F;
        if (runnable != null) {
            cm.r(runnable);
            this.F = null;
        }
        zhc zhcVar = new zhc(this, (byte) 0);
        this.F = zhcVar;
        cm.f3(zhcVar);
    }

    @Override // pg3, ln9
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            cm.r(runnable);
        }
        zhc zhcVar = new zhc(this, (byte) 1);
        this.F = zhcVar;
        cm.f3(zhcVar);
    }

    @Override // pg3
    public final void z(co9 co9Var) {
        lic licVar = this.H;
        iic iicVar = licVar.g1;
        if (iicVar == co9Var.a) {
            iicVar.setTranslationX(0.0f);
            rhc rhcVar = licVar.S;
            if (rhcVar != null) {
                rhcVar.J.clear();
            }
            iic iicVar2 = licVar.g1;
            if (wz8.B(iicVar2)) {
                iicVar2.setTopicIcon(iicVar2.f5);
            }
            licVar.g1 = null;
        }
    }
}
