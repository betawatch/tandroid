// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class twc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dxc b;

    public /* synthetic */ twc(dxc dxcVar, byte b) {
        this.a = b;
        this.b = dxcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rwc j;
        byte b = this.a;
        dxc dxcVar = this.b;
        switch (b) {
            case 0:
                dxcVar.t0 = false;
                dxcVar.h0 = null;
                dxcVar.h0();
                break;
            case 1:
                dxcVar.R();
                break;
            case 2:
                cxc cxcVar = dxcVar.h0;
                if (cxcVar != null && !dxcVar.n0) {
                    if (!dxcVar.v0) {
                        if (dxcVar.q0 && (j = dxcVar.j(cxcVar)) != null) {
                            dxcVar.T(j);
                            break;
                        }
                    } else {
                        dxcVar.o0 = true;
                        dxcVar.i0 = cxcVar;
                        dxcVar.C0 = Float.NaN;
                        dxcVar.F0 = Float.NaN;
                        dxcVar.D0 = 0.0f;
                        dxcVar.M0 = false;
                        dxcVar.E0 = cxcVar.i.b;
                        cxcVar.q.a(0.0f);
                        cxc cxcVar2 = dxcVar.h0;
                        bxc bxcVar = cxcVar2.l;
                        bxcVar.d = 260.0f;
                        bxcVar.e = 0.58f;
                        bxcVar.b = 1.0f;
                        long j2 = dxcVar.O0 + 1;
                        dxcVar.O0 = j2;
                        cxcVar2.I = j2;
                        nl nlVar = cxcVar2.c;
                        nlVar.v0 = true;
                        nlVar.w0(false);
                        dxcVar.performHapticFeedback(0);
                        dxcVar.h0();
                        break;
                    }
                }
                break;
            default:
                if (dxcVar.r0 && dxcVar.h0 != null) {
                    dxcVar.r0 = false;
                    dxcVar.q0 = true;
                    dxcVar.removeCallbacks(dxcVar.C1);
                    ((bf6) dxcVar.d.b).X();
                    dxcVar.getParent().requestDisallowInterceptTouchEvent(true);
                    dxcVar.performHapticFeedback(4);
                    rwc j3 = dxcVar.j(dxcVar.h0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    dxcVar.h0();
                    break;
                }
                break;
        }
    }
}
