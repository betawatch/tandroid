// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class u2d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e3d b;

    public /* synthetic */ u2d(e3d e3dVar, byte b) {
        this.a = b;
        this.b = e3dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s2d j;
        byte b = this.a;
        e3d e3dVar = this.b;
        switch (b) {
            case 0:
                e3dVar.t0 = false;
                e3dVar.h0 = null;
                e3dVar.h0();
                break;
            case 1:
                e3dVar.R();
                break;
            case 2:
                d3d d3dVar = e3dVar.h0;
                if (d3dVar != null && !e3dVar.n0) {
                    if (!e3dVar.v0) {
                        if (e3dVar.q0 && (j = e3dVar.j(d3dVar)) != null) {
                            e3dVar.T(j);
                            break;
                        }
                    } else {
                        e3dVar.o0 = true;
                        e3dVar.i0 = d3dVar;
                        e3dVar.C0 = Float.NaN;
                        e3dVar.F0 = Float.NaN;
                        e3dVar.D0 = 0.0f;
                        e3dVar.M0 = false;
                        e3dVar.E0 = d3dVar.i.b;
                        d3dVar.q.a(0.0f);
                        d3d d3dVar2 = e3dVar.h0;
                        c3d c3dVar = d3dVar2.l;
                        c3dVar.d = 260.0f;
                        c3dVar.e = 0.58f;
                        c3dVar.b = 1.0f;
                        long j2 = e3dVar.O0 + 1;
                        e3dVar.O0 = j2;
                        d3dVar2.I = j2;
                        hm hmVar = d3dVar2.c;
                        hmVar.v0 = true;
                        hmVar.w0(false);
                        e3dVar.performHapticFeedback(0);
                        e3dVar.h0();
                        break;
                    }
                }
                break;
            default:
                if (e3dVar.r0 && e3dVar.h0 != null) {
                    e3dVar.r0 = false;
                    e3dVar.q0 = true;
                    e3dVar.removeCallbacks(e3dVar.C1);
                    ((jj6) e3dVar.d.b).R();
                    e3dVar.getParent().requestDisallowInterceptTouchEvent(true);
                    e3dVar.performHapticFeedback(4);
                    s2d j3 = e3dVar.j(e3dVar.h0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    e3dVar.h0();
                    break;
                }
                break;
        }
    }
}
