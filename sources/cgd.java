// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cgd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mgd b;

    public /* synthetic */ cgd(mgd mgdVar, byte b) {
        this.a = b;
        this.b = mgdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        agd j;
        byte b = this.a;
        mgd mgdVar = this.b;
        switch (b) {
            case 0:
                mgdVar.w0 = false;
                mgdVar.k0 = null;
                mgdVar.h0();
                break;
            case 1:
                mgdVar.R();
                break;
            case 2:
                lgd lgdVar = mgdVar.k0;
                if (lgdVar != null && !mgdVar.q0) {
                    if (!mgdVar.y0) {
                        if (mgdVar.t0 && (j = mgdVar.j(lgdVar)) != null) {
                            mgdVar.T(j);
                            break;
                        }
                    } else {
                        mgdVar.r0 = true;
                        mgdVar.l0 = lgdVar;
                        mgdVar.F0 = Float.NaN;
                        mgdVar.I0 = Float.NaN;
                        mgdVar.G0 = 0.0f;
                        mgdVar.P0 = false;
                        mgdVar.H0 = lgdVar.i.b;
                        lgdVar.q.a(0.0f);
                        lgd lgdVar2 = mgdVar.k0;
                        kgd kgdVar = lgdVar2.l;
                        kgdVar.d = 260.0f;
                        kgdVar.e = 0.58f;
                        kgdVar.b = 1.0f;
                        long j2 = mgdVar.R0 + 1;
                        mgdVar.R0 = j2;
                        lgdVar2.I = j2;
                        in inVar = lgdVar2.c;
                        inVar.y0 = true;
                        inVar.v0(false);
                        mgdVar.performHapticFeedback(0);
                        mgdVar.h0();
                        break;
                    }
                }
                break;
            default:
                if (mgdVar.u0 && mgdVar.k0 != null) {
                    mgdVar.u0 = false;
                    mgdVar.t0 = true;
                    mgdVar.removeCallbacks(mgdVar.F1);
                    ((cq6) mgdVar.d.b).R();
                    mgdVar.getParent().requestDisallowInterceptTouchEvent(true);
                    mgdVar.performHapticFeedback(4);
                    agd j3 = mgdVar.j(mgdVar.k0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    mgdVar.h0();
                    break;
                }
                break;
        }
    }
}
