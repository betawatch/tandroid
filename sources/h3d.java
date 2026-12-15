// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h3d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r3d b;

    public /* synthetic */ h3d(r3d r3dVar, byte b) {
        this.a = b;
        this.b = r3dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f3d j;
        byte b = this.a;
        r3d r3dVar = this.b;
        switch (b) {
            case 0:
                r3dVar.t0 = false;
                r3dVar.h0 = null;
                r3dVar.h0();
                break;
            case 1:
                r3dVar.R();
                break;
            case 2:
                q3d q3dVar = r3dVar.h0;
                if (q3dVar != null && !r3dVar.n0) {
                    if (!r3dVar.v0) {
                        if (r3dVar.q0 && (j = r3dVar.j(q3dVar)) != null) {
                            r3dVar.T(j);
                            break;
                        }
                    } else {
                        r3dVar.o0 = true;
                        r3dVar.i0 = q3dVar;
                        r3dVar.C0 = Float.NaN;
                        r3dVar.F0 = Float.NaN;
                        r3dVar.D0 = 0.0f;
                        r3dVar.M0 = false;
                        r3dVar.E0 = q3dVar.i.b;
                        q3dVar.q.a(0.0f);
                        q3d q3dVar2 = r3dVar.h0;
                        p3d p3dVar = q3dVar2.l;
                        p3dVar.d = 260.0f;
                        p3dVar.e = 0.58f;
                        p3dVar.b = 1.0f;
                        long j2 = r3dVar.O0 + 1;
                        r3dVar.O0 = j2;
                        q3dVar2.I = j2;
                        hm hmVar = q3dVar2.c;
                        hmVar.v0 = true;
                        hmVar.w0(false);
                        r3dVar.performHapticFeedback(0);
                        r3dVar.h0();
                        break;
                    }
                }
                break;
            default:
                if (r3dVar.r0 && r3dVar.h0 != null) {
                    r3dVar.r0 = false;
                    r3dVar.q0 = true;
                    r3dVar.removeCallbacks(r3dVar.C1);
                    ((oj6) r3dVar.d.b).R();
                    r3dVar.getParent().requestDisallowInterceptTouchEvent(true);
                    r3dVar.performHapticFeedback(4);
                    f3d j3 = r3dVar.j(r3dVar.h0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    r3dVar.h0();
                    break;
                }
                break;
        }
    }
}
