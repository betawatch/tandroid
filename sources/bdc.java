// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bdc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ldc b;

    public /* synthetic */ bdc(ldc ldcVar, byte b) {
        this.a = b;
        this.b = ldcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cc6 cc6Var;
        byte b = this.a;
        ldc ldcVar = this.b;
        switch (b) {
            case 0:
                ldcVar.P = null;
                ldcVar.j();
                break;
            default:
                long j = ldcVar.b;
                if (!ldcVar.d && ldcVar.y > 0.0f && (cc6Var = (cc6) ldcVar.r.getLayoutManager()) != null && cc6Var.M0() >= ldcVar.s.c.size() - 3) {
                    if (!ldcVar.i()) {
                        sbc sbcVar = pk7.u1(ldcVar.a).j4;
                        long j2 = -j;
                        if (!sbcVar.f(j2)) {
                            sbcVar.p(j2);
                            break;
                        }
                    } else {
                        ldcVar.j();
                        break;
                    }
                }
                break;
        }
    }
}
