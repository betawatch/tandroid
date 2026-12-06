// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class i5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n5a b;

    public /* synthetic */ i5a(n5a n5aVar, byte b) {
        this.a = b;
        this.b = n5aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n5a n5aVar = this.b;
        switch (b) {
            case 0:
                i5a i5aVar = n5aVar.a0;
                if (n5aVar.x != null) {
                    n5aVar.b0 = r1.S() / n5aVar.x.U();
                    m5a m5aVar = n5aVar.O;
                    if (m5aVar != null) {
                        m5aVar.Dc = (n5aVar.x.U() - n5aVar.x.S()) / 1000;
                        n5aVar.O.U3();
                        a6a seekBarWaveform = n5aVar.O.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = n5aVar.b0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            qd2 qd2Var = seekBarWaveform.n;
                            if (qd2Var != null) {
                                qd2Var.invalidate();
                            }
                        }
                    }
                    if (n5aVar.x.c0()) {
                        ul.r(i5aVar);
                        ul.f3(i5aVar, 16L);
                        break;
                    }
                }
                break;
            case 1:
                n5aVar.c();
                break;
            case 2:
                n5aVar.b();
                break;
            default:
                if (n5aVar.d == null) {
                    ul.e3(new i5a(n5aVar, (byte) 2));
                    qd2 qd2Var2 = n5aVar.P;
                    if (qd2Var2 != null) {
                        qd2Var2.setVisibility(0);
                        n5aVar.P.invalidate();
                    }
                }
                MediaController.z().J0();
                break;
        }
    }
}
