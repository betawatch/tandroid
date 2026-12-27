// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kze implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uze b;

    public /* synthetic */ kze(uze uzeVar, byte b) {
        this.a = b;
        this.b = uzeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ize j;
        byte b = this.a;
        uze uzeVar = this.b;
        switch (b) {
            case 0:
                uzeVar.w0 = false;
                uzeVar.k0 = null;
                uzeVar.h0();
                break;
            case 1:
                uzeVar.R();
                break;
            case 2:
                tze tzeVar = uzeVar.k0;
                if (tzeVar != null && !uzeVar.q0) {
                    if (!uzeVar.y0) {
                        if (uzeVar.t0 && (j = uzeVar.j(tzeVar)) != null) {
                            uzeVar.T(j);
                            break;
                        }
                    } else {
                        uzeVar.r0 = true;
                        uzeVar.l0 = tzeVar;
                        uzeVar.F0 = Float.NaN;
                        uzeVar.I0 = Float.NaN;
                        uzeVar.G0 = 0.0f;
                        uzeVar.P0 = false;
                        uzeVar.H0 = tzeVar.i.b;
                        tzeVar.q.a(0.0f);
                        tze tzeVar2 = uzeVar.k0;
                        sze szeVar = tzeVar2.l;
                        szeVar.d = 260.0f;
                        szeVar.e = 0.58f;
                        szeVar.b = 1.0f;
                        long j2 = uzeVar.R0 + 1;
                        uzeVar.R0 = j2;
                        tzeVar2.I = j2;
                        gn gnVar = tzeVar2.c;
                        gnVar.y0 = true;
                        gnVar.v0(false);
                        uzeVar.performHapticFeedback(0);
                        uzeVar.h0();
                        break;
                    }
                }
                break;
            default:
                if (uzeVar.u0 && uzeVar.k0 != null) {
                    uzeVar.u0 = false;
                    uzeVar.t0 = true;
                    uzeVar.removeCallbacks(uzeVar.F1);
                    ((lxe) uzeVar.d.b).R();
                    uzeVar.getParent().requestDisallowInterceptTouchEvent(true);
                    uzeVar.performHapticFeedback(4);
                    ize j3 = uzeVar.j(uzeVar.k0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    uzeVar.h0();
                    break;
                }
                break;
        }
    }
}
