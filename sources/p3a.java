// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u3a b;

    public /* synthetic */ p3a(u3a u3aVar, byte b) {
        this.a = b;
        this.b = u3aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u3a u3aVar = this.b;
        switch (b) {
            case 0:
                p3a p3aVar = u3aVar.a0;
                if (u3aVar.x != null) {
                    u3aVar.b0 = r1.S() / u3aVar.x.U();
                    t3a t3aVar = u3aVar.O;
                    if (t3aVar != null) {
                        t3aVar.Fc = (u3aVar.x.U() - u3aVar.x.S()) / 1000;
                        u3aVar.O.X3();
                        h4a seekBarWaveform = u3aVar.O.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = u3aVar.b0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            ld2 ld2Var = seekBarWaveform.n;
                            if (ld2Var != null) {
                                ld2Var.invalidate();
                            }
                        }
                    }
                    if (u3aVar.x.c0()) {
                        ol.r(p3aVar);
                        ol.e3(p3aVar, 16L);
                        break;
                    }
                }
                break;
            case 1:
                u3aVar.c();
                break;
            case 2:
                u3aVar.b();
                break;
            default:
                if (u3aVar.d == null) {
                    ol.d3(new p3a(u3aVar, (byte) 2));
                    ld2 ld2Var2 = u3aVar.P;
                    if (ld2Var2 != null) {
                        ld2Var2.setVisibility(0);
                        u3aVar.P.invalidate();
                    }
                }
                MediaController.y().I0();
                break;
        }
    }
}
