// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
                            md2 md2Var = seekBarWaveform.n;
                            if (md2Var != null) {
                                md2Var.invalidate();
                            }
                        }
                    }
                    if (v3aVar.x.c0()) {
                        pl.r(q3aVar);
                        pl.f3(q3aVar, 16L);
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
                    pl.e3(new q3a(v3aVar, (byte) 2));
                    md2 md2Var2 = v3aVar.P;
                    if (md2Var2 != null) {
                        md2Var2.setVisibility(0);
                        v3aVar.P.invalidate();
                    }
                }
                MediaController.z().J0();
                break;
        }
    }
}
