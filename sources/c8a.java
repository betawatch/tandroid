// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class c8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i8a b;

    public /* synthetic */ c8a(i8a i8aVar, byte b) {
        this.a = b;
        this.b = i8aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i8a i8aVar = this.b;
        switch (b) {
            case 0:
                c8a c8aVar = i8aVar.e0;
                if (i8aVar.x != null) {
                    i8aVar.f0 = r1.S() / i8aVar.x.U();
                    h8a h8aVar = i8aVar.R;
                    if (h8aVar != null) {
                        h8aVar.nd = (i8aVar.x.U() - i8aVar.x.S()) / 1000;
                        i8aVar.R.s4();
                        z8a seekBarWaveform = i8aVar.R.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = i8aVar.f0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            pd2 pd2Var = seekBarWaveform.n;
                            if (pd2Var != null) {
                                pd2Var.invalidate();
                            }
                        }
                    }
                    if (i8aVar.x.c0()) {
                        nm.r(c8aVar);
                        nm.i3(c8aVar, 16L);
                        break;
                    }
                }
                break;
            case 1:
                i8aVar.c();
                break;
            case 2:
                i8aVar.b();
                break;
            default:
                if (i8aVar.d == null) {
                    nm.h3(new c8a(i8aVar, (byte) 2));
                    pd2 pd2Var2 = i8aVar.S;
                    if (pd2Var2 != null) {
                        pd2Var2.setVisibility(0);
                        i8aVar.S.invalidate();
                    }
                }
                MediaController.x().D0();
                break;
        }
    }
}
