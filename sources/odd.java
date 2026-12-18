// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class odd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zdd b;

    public /* synthetic */ odd(zdd zddVar, byte b) {
        this.a = b;
        this.b = zddVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mdd j;
        byte b = this.a;
        zdd zddVar = this.b;
        switch (b) {
            case 0:
                zddVar.w0 = false;
                zddVar.k0 = null;
                zddVar.h0();
                break;
            case 1:
                zddVar.R();
                break;
            case 2:
                ydd yddVar = zddVar.k0;
                if (yddVar != null && !zddVar.q0) {
                    if (!zddVar.y0) {
                        if (zddVar.t0 && (j = zddVar.j(yddVar)) != null) {
                            zddVar.T(j);
                            break;
                        }
                    } else {
                        zddVar.r0 = true;
                        zddVar.l0 = yddVar;
                        zddVar.F0 = Float.NaN;
                        zddVar.I0 = Float.NaN;
                        zddVar.G0 = 0.0f;
                        zddVar.P0 = false;
                        zddVar.H0 = yddVar.i.b;
                        yddVar.q.a(0.0f);
                        ydd yddVar2 = zddVar.k0;
                        xdd xddVar = yddVar2.l;
                        xddVar.d = 260.0f;
                        xddVar.e = 0.58f;
                        xddVar.b = 1.0f;
                        long j2 = zddVar.R0 + 1;
                        zddVar.R0 = j2;
                        yddVar2.I = j2;
                        im imVar = yddVar2.c;
                        imVar.y0 = true;
                        imVar.v0(false);
                        zddVar.performHapticFeedback(0);
                        zddVar.h0();
                        break;
                    }
                }
                break;
            default:
                if (zddVar.u0 && zddVar.k0 != null) {
                    zddVar.u0 = false;
                    zddVar.t0 = true;
                    zddVar.removeCallbacks(zddVar.F1);
                    ((to6) zddVar.d.b).R();
                    zddVar.getParent().requestDisallowInterceptTouchEvent(true);
                    zddVar.performHapticFeedback(4);
                    mdd j3 = zddVar.j(zddVar.k0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    zddVar.h0();
                    break;
                }
                break;
        }
    }
}
