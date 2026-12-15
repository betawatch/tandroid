// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h7a b;

    public /* synthetic */ c7a(h7a h7aVar, byte b) {
        this.a = b;
        this.b = h7aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h7a h7aVar = this.b;
        switch (b) {
            case 0:
                c7a c7aVar = h7aVar.a0;
                if (h7aVar.x != null) {
                    h7aVar.b0 = r1.S() / h7aVar.x.U();
                    g7a g7aVar = h7aVar.O;
                    if (g7aVar != null) {
                        g7aVar.Jc = (h7aVar.x.U() - h7aVar.x.S()) / 1000;
                        h7aVar.O.b4();
                        w7a seekBarWaveform = h7aVar.O.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = h7aVar.b0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            yd2 yd2Var = seekBarWaveform.n;
                            if (yd2Var != null) {
                                yd2Var.invalidate();
                            }
                        }
                    }
                    if (h7aVar.x.c0()) {
                        bm.r(c7aVar);
                        bm.g3(c7aVar, 16L);
                        break;
                    }
                }
                break;
            case 1:
                h7aVar.c();
                break;
            case 2:
                h7aVar.b();
                break;
            default:
                if (h7aVar.d == null) {
                    bm.f3(new c7a(h7aVar, (byte) 2));
                    yd2 yd2Var2 = h7aVar.P;
                    if (yd2Var2 != null) {
                        yd2Var2.setVisibility(0);
                        h7aVar.P.invalidate();
                    }
                }
                MediaController.y().D0();
                break;
        }
    }
}
