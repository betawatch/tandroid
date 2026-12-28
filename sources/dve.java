// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dve implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nve b;

    public /* synthetic */ dve(nve nveVar, byte b) {
        this.a = b;
        this.b = nveVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tb6 tb6Var;
        byte b = this.a;
        nve nveVar = this.b;
        switch (b) {
            case 0:
                nveVar.S = null;
                nveVar.j();
                break;
            default:
                long j = nveVar.b;
                if (!nveVar.d && nveVar.y > 0.0f && (tb6Var = (tb6) nveVar.r.getLayoutManager()) != null && tb6Var.M0() >= nveVar.s.c.size() - 3) {
                    if (!nveVar.i()) {
                        tte tteVar = gj7.w1(nveVar.a).m4;
                        long j2 = -j;
                        if (!tteVar.f(j2)) {
                            tteVar.p(j2);
                            break;
                        }
                    } else {
                        nveVar.j();
                        break;
                    }
                }
                break;
        }
    }
}
