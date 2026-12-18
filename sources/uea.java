// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zea b;

    public /* synthetic */ uea(zea zeaVar, byte b) {
        this.a = b;
        this.b = zeaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zea zeaVar = this.b;
        switch (b) {
            case 0:
                uea ueaVar = zeaVar.e0;
                if (zeaVar.x != null) {
                    zeaVar.f0 = r1.S() / zeaVar.x.U();
                    yea yeaVar = zeaVar.R;
                    if (yeaVar != null) {
                        yeaVar.Qc = (zeaVar.x.U() - zeaVar.x.S()) / 1000;
                        zeaVar.R.d4();
                        qfa seekBarWaveform = zeaVar.R.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = zeaVar.f0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            bf2 bf2Var = seekBarWaveform.n;
                            if (bf2Var != null) {
                                bf2Var.invalidate();
                            }
                        }
                    }
                    if (zeaVar.x.c0()) {
                        cm.r(ueaVar);
                        cm.g3(ueaVar, 16L);
                        break;
                    }
                }
                break;
            case 1:
                zeaVar.c();
                break;
            case 2:
                zeaVar.b();
                break;
            default:
                if (zeaVar.d == null) {
                    cm.f3(new uea(zeaVar, (byte) 2));
                    bf2 bf2Var2 = zeaVar.S;
                    if (bf2Var2 != null) {
                        bf2Var2.setVisibility(0);
                        zeaVar.S.invalidate();
                    }
                }
                MediaController.x().D0();
                break;
        }
    }
}
