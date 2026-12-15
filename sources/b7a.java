// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g7a b;

    public /* synthetic */ b7a(g7a g7aVar, byte b) {
        this.a = b;
        this.b = g7aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g7a g7aVar = this.b;
        switch (b) {
            case 0:
                b7a b7aVar = g7aVar.a0;
                if (g7aVar.x != null) {
                    g7aVar.b0 = r1.S() / g7aVar.x.U();
                    f7a f7aVar = g7aVar.O;
                    if (f7aVar != null) {
                        f7aVar.Jc = (g7aVar.x.U() - g7aVar.x.S()) / 1000;
                        g7aVar.O.b4();
                        v7a seekBarWaveform = g7aVar.O.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = g7aVar.b0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            yd2 yd2Var = seekBarWaveform.n;
                            if (yd2Var != null) {
                                yd2Var.invalidate();
                            }
                        }
                    }
                    if (g7aVar.x.c0()) {
                        bm.r(b7aVar);
                        bm.g3(b7aVar, 16L);
                        break;
                    }
                }
                break;
            case 1:
                g7aVar.c();
                break;
            case 2:
                g7aVar.b();
                break;
            default:
                if (g7aVar.d == null) {
                    bm.f3(new b7a(g7aVar, (byte) 2));
                    yd2 yd2Var2 = g7aVar.P;
                    if (yd2Var2 != null) {
                        yd2Var2.setVisibility(0);
                        g7aVar.P.invalidate();
                    }
                }
                MediaController.y().D0();
                break;
        }
    }
}
