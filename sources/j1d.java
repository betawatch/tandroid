// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j1d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t1d b;

    public /* synthetic */ j1d(t1d t1dVar, byte b) {
        this.a = b;
        this.b = t1dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h1d j;
        byte b = this.a;
        t1d t1dVar = this.b;
        switch (b) {
            case 0:
                t1dVar.t0 = false;
                t1dVar.h0 = null;
                t1dVar.h0();
                break;
            case 1:
                t1dVar.R();
                break;
            case 2:
                s1d s1dVar = t1dVar.h0;
                if (s1dVar != null && !t1dVar.n0) {
                    if (!t1dVar.v0) {
                        if (t1dVar.q0 && (j = t1dVar.j(s1dVar)) != null) {
                            t1dVar.T(j);
                            break;
                        }
                    } else {
                        t1dVar.o0 = true;
                        t1dVar.i0 = s1dVar;
                        t1dVar.C0 = Float.NaN;
                        t1dVar.F0 = Float.NaN;
                        t1dVar.D0 = 0.0f;
                        t1dVar.M0 = false;
                        t1dVar.E0 = s1dVar.i.b;
                        s1dVar.q.a(0.0f);
                        s1d s1dVar2 = t1dVar.h0;
                        r1d r1dVar = s1dVar2.l;
                        r1dVar.d = 260.0f;
                        r1dVar.e = 0.58f;
                        r1dVar.b = 1.0f;
                        long j2 = t1dVar.O0 + 1;
                        t1dVar.O0 = j2;
                        s1dVar2.I = j2;
                        hm hmVar = s1dVar2.c;
                        hmVar.v0 = true;
                        hmVar.w0(false);
                        t1dVar.performHapticFeedback(0);
                        t1dVar.h0();
                        break;
                    }
                }
                break;
            default:
                if (t1dVar.r0 && t1dVar.h0 != null) {
                    t1dVar.r0 = false;
                    t1dVar.q0 = true;
                    t1dVar.removeCallbacks(t1dVar.C1);
                    ((oi6) t1dVar.d.b).R();
                    t1dVar.getParent().requestDisallowInterceptTouchEvent(true);
                    t1dVar.performHapticFeedback(4);
                    h1d j3 = t1dVar.j(t1dVar.h0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    t1dVar.h0();
                    break;
                }
                break;
        }
    }
}
