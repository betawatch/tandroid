// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f3a b;

    public /* synthetic */ a3a(f3a f3aVar, byte b) {
        this.a = b;
        this.b = f3aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f3a f3aVar = this.b;
        switch (b) {
            case 0:
                a3a a3aVar = f3aVar.a0;
                if (f3aVar.x != null) {
                    f3aVar.b0 = r1.S() / f3aVar.x.U();
                    e3a e3aVar = f3aVar.O;
                    if (e3aVar != null) {
                        e3aVar.Cc = (f3aVar.x.U() - f3aVar.x.S()) / 1000;
                        f3aVar.O.W3();
                        s3a seekBarWaveform = f3aVar.O.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = f3aVar.b0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            yc2 yc2Var = seekBarWaveform.n;
                            if (yc2Var != null) {
                                yc2Var.invalidate();
                            }
                        }
                    }
                    if (f3aVar.x.c0()) {
                        gl.r(a3aVar);
                        gl.e3(a3aVar, 16L);
                        break;
                    }
                }
                break;
            case 1:
                f3aVar.c();
                break;
            case 2:
                f3aVar.b();
                break;
            default:
                if (f3aVar.d == null) {
                    gl.d3(new a3a(f3aVar, (byte) 2));
                    yc2 yc2Var2 = f3aVar.P;
                    if (yc2Var2 != null) {
                        yc2Var2.setVisibility(0);
                        f3aVar.P.invalidate();
                    }
                }
                MediaController.z().J0();
                break;
        }
    }
}
