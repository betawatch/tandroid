// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx9 b;

    public /* synthetic */ sx9(yx9 yx9Var, byte b) {
        this.a = b;
        this.b = yx9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yx9 yx9Var = this.b;
        switch (b) {
            case 0:
                sx9 sx9Var = yx9Var.e0;
                if (yx9Var.x != null) {
                    yx9Var.f0 = r1.S() / yx9Var.x.U();
                    xx9 xx9Var = yx9Var.R;
                    if (xx9Var != null) {
                        xx9Var.nd = (yx9Var.x.U() - yx9Var.x.S()) / 1000;
                        yx9Var.R.s4();
                        oy9 seekBarWaveform = yx9Var.R.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = yx9Var.f0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            nb2 nb2Var = seekBarWaveform.n;
                            if (nb2Var != null) {
                                nb2Var.invalidate();
                            }
                        }
                    }
                    if (yx9Var.x.c0()) {
                        pm.r(sx9Var);
                        pm.i3(sx9Var, 16L);
                        break;
                    }
                }
                break;
            case 1:
                yx9Var.c();
                break;
            case 2:
                yx9Var.b();
                break;
            default:
                if (yx9Var.d == null) {
                    pm.h3(new sx9(yx9Var, (byte) 2));
                    nb2 nb2Var2 = yx9Var.S;
                    if (nb2Var2 != null) {
                        nb2Var2.setVisibility(0);
                        yx9Var.S.invalidate();
                    }
                }
                MediaController.x().D0();
                break;
        }
    }
}
