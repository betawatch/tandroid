// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class u5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z5a b;

    public /* synthetic */ u5a(z5a z5aVar, byte b) {
        this.a = b;
        this.b = z5aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z5a z5aVar = this.b;
        switch (b) {
            case 0:
                u5a u5aVar = z5aVar.a0;
                if (z5aVar.x != null) {
                    z5aVar.b0 = r1.S() / z5aVar.x.U();
                    y5a y5aVar = z5aVar.O;
                    if (y5aVar != null) {
                        y5aVar.Gc = (z5aVar.x.U() - z5aVar.x.S()) / 1000;
                        z5aVar.O.Y3();
                        o6a seekBarWaveform = z5aVar.O.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = z5aVar.b0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            td2 td2Var = seekBarWaveform.n;
                            if (td2Var != null) {
                                td2Var.invalidate();
                            }
                        }
                    }
                    if (z5aVar.x.c0()) {
                        am.r(u5aVar);
                        am.g3(u5aVar, 16L);
                        break;
                    }
                }
                break;
            case 1:
                z5aVar.c();
                break;
            case 2:
                z5aVar.b();
                break;
            default:
                if (z5aVar.d == null) {
                    am.f3(new u5a(z5aVar, (byte) 2));
                    td2 td2Var2 = z5aVar.P;
                    if (td2Var2 != null) {
                        td2Var2.setVisibility(0);
                        z5aVar.P.invalidate();
                    }
                }
                MediaController.y().E0();
                break;
        }
    }
}
