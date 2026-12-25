// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class pjc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zjc b;

    public /* synthetic */ pjc(zjc zjcVar, byte b) {
        this.a = b;
        this.b = zjcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bi6 bi6Var;
        byte b = this.a;
        zjc zjcVar = this.b;
        switch (b) {
            case 0:
                zjcVar.S = null;
                zjcVar.j();
                break;
            default:
                long j = zjcVar.b;
                if (!zjcVar.d && zjcVar.y > 0.0f && (bi6Var = (bi6) zjcVar.r.getLayoutManager()) != null && bi6Var.M0() >= zjcVar.s.c.size() - 3) {
                    if (!zjcVar.i()) {
                        gic gicVar = cq7.w1(zjcVar.a).m4;
                        long j2 = -j;
                        if (!gicVar.f(j2)) {
                            gicVar.p(j2);
                            break;
                        }
                    } else {
                        zjcVar.j();
                        break;
                    }
                }
                break;
        }
    }
}
