// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class c2a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i2a b;

    public /* synthetic */ c2a(i2a i2aVar, byte b) {
        this.a = b;
        this.b = i2aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i2a i2aVar = this.b;
        switch (b) {
            case 0:
                c2a c2aVar = i2aVar.e0;
                if (i2aVar.x != null) {
                    i2aVar.f0 = r1.S() / i2aVar.x.U();
                    h2a h2aVar = i2aVar.R;
                    if (h2aVar != null) {
                        h2aVar.nd = (i2aVar.x.U() - i2aVar.x.S()) / 1000;
                        i2aVar.R.s4();
                        y2a seekBarWaveform = i2aVar.R.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = i2aVar.f0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            hc2 hc2Var = seekBarWaveform.n;
                            if (hc2Var != null) {
                                hc2Var.invalidate();
                            }
                        }
                    }
                    if (i2aVar.x.c0()) {
                        pm.r(c2aVar);
                        pm.i3(c2aVar, 16L);
                        break;
                    }
                }
                break;
            case 1:
                i2aVar.c();
                break;
            case 2:
                i2aVar.b();
                break;
            default:
                if (i2aVar.d == null) {
                    pm.h3(new c2a(i2aVar, (byte) 2));
                    hc2 hc2Var2 = i2aVar.S;
                    if (hc2Var2 != null) {
                        hc2Var2.setVisibility(0);
                        i2aVar.S.invalidate();
                    }
                }
                MediaController.x().D0();
                break;
        }
    }
}
