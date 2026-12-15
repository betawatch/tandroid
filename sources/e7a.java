// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j7a b;

    public /* synthetic */ e7a(j7a j7aVar, byte b) {
        this.a = b;
        this.b = j7aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j7a j7aVar = this.b;
        switch (b) {
            case 0:
                e7a e7aVar = j7aVar.a0;
                if (j7aVar.x != null) {
                    j7aVar.b0 = r1.S() / j7aVar.x.U();
                    i7a i7aVar = j7aVar.O;
                    if (i7aVar != null) {
                        i7aVar.Jc = (j7aVar.x.U() - j7aVar.x.S()) / 1000;
                        j7aVar.O.b4();
                        y7a seekBarWaveform = j7aVar.O.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = j7aVar.b0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            yd2 yd2Var = seekBarWaveform.n;
                            if (yd2Var != null) {
                                yd2Var.invalidate();
                            }
                        }
                    }
                    if (j7aVar.x.c0()) {
                        bm.r(e7aVar);
                        bm.g3(e7aVar, 16L);
                        break;
                    }
                }
                break;
            case 1:
                j7aVar.c();
                break;
            case 2:
                j7aVar.b();
                break;
            default:
                if (j7aVar.d == null) {
                    bm.f3(new e7a(j7aVar, (byte) 2));
                    yd2 yd2Var2 = j7aVar.P;
                    if (yd2Var2 != null) {
                        yd2Var2.setVisibility(0);
                        j7aVar.P.invalidate();
                    }
                }
                MediaController.y().D0();
                break;
        }
    }
}
