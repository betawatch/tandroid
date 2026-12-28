// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n6a b;

    public /* synthetic */ h6a(n6a n6aVar, byte b) {
        this.a = b;
        this.b = n6aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n6a n6aVar = this.b;
        switch (b) {
            case 0:
                h6a h6aVar = n6aVar.e0;
                if (n6aVar.x != null) {
                    n6aVar.f0 = r1.S() / n6aVar.x.U();
                    m6a m6aVar = n6aVar.R;
                    if (m6aVar != null) {
                        m6aVar.Zc = (n6aVar.x.U() - n6aVar.x.S()) / 1000;
                        n6aVar.R.o4();
                        d7a seekBarWaveform = n6aVar.R.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = n6aVar.f0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            od2 od2Var = seekBarWaveform.n;
                            if (od2Var != null) {
                                od2Var.invalidate();
                            }
                        }
                    }
                    if (n6aVar.x.c0()) {
                        nm.r(h6aVar);
                        nm.i3(h6aVar, 16L);
                        break;
                    }
                }
                break;
            case 1:
                n6aVar.c();
                break;
            case 2:
                n6aVar.b();
                break;
            default:
                if (n6aVar.d == null) {
                    nm.h3(new h6a(n6aVar, (byte) 2));
                    od2 od2Var2 = n6aVar.S;
                    if (od2Var2 != null) {
                        od2Var2.setVisibility(0);
                        n6aVar.S.invalidate();
                    }
                }
                MediaController.x().D0();
                break;
        }
    }
}
