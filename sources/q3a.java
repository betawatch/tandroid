// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v3a b;

    public /* synthetic */ q3a(v3a v3aVar, byte b) {
        this.a = b;
        this.b = v3aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v3a v3aVar = this.b;
        switch (b) {
            case 0:
                q3a q3aVar = v3aVar.a0;
                if (v3aVar.x != null) {
                    v3aVar.b0 = r1.S() / v3aVar.x.U();
                    u3a u3aVar = v3aVar.O;
                    if (u3aVar != null) {
                        u3aVar.Fc = (v3aVar.x.U() - v3aVar.x.S()) / 1000;
                        v3aVar.O.X3();
                        i4a seekBarWaveform = v3aVar.O.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = v3aVar.b0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            ld2 ld2Var = seekBarWaveform.n;
                            if (ld2Var != null) {
                                ld2Var.invalidate();
                            }
                        }
                    }
                    if (v3aVar.x.c0()) {
                        ol.r(q3aVar);
                        ol.e3(q3aVar, 16L);
                        break;
                    }
                }
                break;
            case 1:
                v3aVar.c();
                break;
            case 2:
                v3aVar.b();
                break;
            default:
                if (v3aVar.d == null) {
                    ol.d3(new q3a(v3aVar, (byte) 2));
                    ld2 ld2Var2 = v3aVar.P;
                    if (ld2Var2 != null) {
                        ld2Var2.setVisibility(0);
                        v3aVar.P.invalidate();
                    }
                }
                MediaController.y().I0();
                break;
        }
    }
}
