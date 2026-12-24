// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fkc extends th3 {
    public Runnable F;
    public int G;
    public final /* synthetic */ qkc H;

    public fkc(qkc qkcVar) {
        this.H = qkcVar;
    }

    @Override // th3
    public final void F() {
        if (this.G == -1) {
            this.G = this.H.getNotificationCenter().p(null, this.G, false);
            Runnable runnable = this.F;
            if (runnable != null) {
                cn.r(runnable);
                this.F = null;
            }
        }
    }

    @Override // th3
    public final void N() {
        Runnable runnable = this.F;
        if (runnable != null) {
            cn.r(runnable);
            this.F = null;
        }
        ekc ekcVar = new ekc(this, (byte) 0);
        this.F = ekcVar;
        cn.g3(ekcVar);
    }

    @Override // th3, ep9
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            cn.r(runnable);
        }
        ekc ekcVar = new ekc(this, (byte) 1);
        this.F = ekcVar;
        cn.g3(ekcVar);
    }

    @Override // th3
    public final void z(vp9 vp9Var) {
        qkc qkcVar = this.H;
        nkc nkcVar = qkcVar.g1;
        if (nkcVar == vp9Var.a) {
            nkcVar.setTranslationX(0.0f);
            wjc wjcVar = qkcVar.S;
            if (wjcVar != null) {
                wjcVar.J.clear();
            }
            nkc nkcVar2 = qkcVar.g1;
            if (j19.B(nkcVar2)) {
                nkcVar2.setTopicIcon(nkcVar2.f5);
            }
            qkcVar.g1 = null;
        }
    }
}
