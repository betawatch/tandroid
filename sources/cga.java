// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cga implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iga b;

    public /* synthetic */ cga(iga igaVar, byte b) {
        this.a = b;
        this.b = igaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iga igaVar = this.b;
        switch (b) {
            case 0:
                cga cgaVar = igaVar.e0;
                if (igaVar.x != null) {
                    igaVar.f0 = r1.S() / igaVar.x.U();
                    hga hgaVar = igaVar.R;
                    if (hgaVar != null) {
                        hgaVar.Zc = (igaVar.x.U() - igaVar.x.S()) / 1000;
                        igaVar.R.o4();
                        yga seekBarWaveform = igaVar.R.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = igaVar.f0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            wf2 wf2Var = seekBarWaveform.n;
                            if (wf2Var != null) {
                                wf2Var.invalidate();
                            }
                        }
                    }
                    if (igaVar.x.c0()) {
                        an.r(cgaVar);
                        an.i3(cgaVar, 16L);
                        break;
                    }
                }
                break;
            case 1:
                igaVar.c();
                break;
            case 2:
                igaVar.b();
                break;
            default:
                if (igaVar.d == null) {
                    an.h3(new cga(igaVar, (byte) 2));
                    wf2 wf2Var2 = igaVar.S;
                    if (wf2Var2 != null) {
                        wf2Var2.setVisibility(0);
                        igaVar.S.invalidate();
                    }
                }
                MediaController.x().D0();
                break;
        }
    }
}
