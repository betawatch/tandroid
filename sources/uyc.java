// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uyc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ezc b;

    public /* synthetic */ uyc(ezc ezcVar, byte b) {
        this.a = b;
        this.b = ezcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        syc j;
        byte b = this.a;
        ezc ezcVar = this.b;
        switch (b) {
            case 0:
                ezcVar.t0 = false;
                ezcVar.h0 = null;
                ezcVar.h0();
                break;
            case 1:
                ezcVar.R();
                break;
            case 2:
                dzc dzcVar = ezcVar.h0;
                if (dzcVar != null && !ezcVar.n0) {
                    if (!ezcVar.v0) {
                        if (ezcVar.q0 && (j = ezcVar.j(dzcVar)) != null) {
                            ezcVar.T(j);
                            break;
                        }
                    } else {
                        ezcVar.o0 = true;
                        ezcVar.i0 = dzcVar;
                        ezcVar.C0 = Float.NaN;
                        ezcVar.F0 = Float.NaN;
                        ezcVar.D0 = 0.0f;
                        ezcVar.M0 = false;
                        ezcVar.E0 = dzcVar.i.b;
                        dzcVar.q.a(0.0f);
                        dzc dzcVar2 = ezcVar.h0;
                        czc czcVar = dzcVar2.l;
                        czcVar.d = 260.0f;
                        czcVar.e = 0.58f;
                        czcVar.b = 1.0f;
                        long j2 = ezcVar.O0 + 1;
                        ezcVar.O0 = j2;
                        dzcVar2.I = j2;
                        ul ulVar = dzcVar2.c;
                        ulVar.v0 = true;
                        ulVar.w0(false);
                        ezcVar.performHapticFeedback(0);
                        ezcVar.h0();
                        break;
                    }
                }
                break;
            default:
                if (ezcVar.r0 && ezcVar.h0 != null) {
                    ezcVar.r0 = false;
                    ezcVar.q0 = true;
                    ezcVar.removeCallbacks(ezcVar.C1);
                    ((tg6) ezcVar.d.b).Z();
                    ezcVar.getParent().requestDisallowInterceptTouchEvent(true);
                    ezcVar.performHapticFeedback(4);
                    syc j3 = ezcVar.j(ezcVar.h0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    ezcVar.h0();
                    break;
                }
                break;
        }
    }
}
