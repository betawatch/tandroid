// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dfa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jfa b;

    public /* synthetic */ dfa(jfa jfaVar, byte b) {
        this.a = b;
        this.b = jfaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jfa jfaVar = this.b;
        switch (b) {
            case 0:
                dfa dfaVar = jfaVar.e0;
                if (jfaVar.x != null) {
                    jfaVar.f0 = r1.S() / jfaVar.x.U();
                    ifa ifaVar = jfaVar.R;
                    if (ifaVar != null) {
                        ifaVar.Zc = (jfaVar.x.U() - jfaVar.x.S()) / 1000;
                        jfaVar.R.o4();
                        zfa seekBarWaveform = jfaVar.R.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = jfaVar.f0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            vf2 vf2Var = seekBarWaveform.n;
                            if (vf2Var != null) {
                                vf2Var.invalidate();
                            }
                        }
                    }
                    if (jfaVar.x.c0()) {
                        an.r(dfaVar);
                        an.i3(dfaVar, 16L);
                        break;
                    }
                }
                break;
            case 1:
                jfaVar.c();
                break;
            case 2:
                jfaVar.b();
                break;
            default:
                if (jfaVar.d == null) {
                    an.h3(new dfa(jfaVar, (byte) 2));
                    vf2 vf2Var2 = jfaVar.S;
                    if (vf2Var2 != null) {
                        vf2Var2.setVisibility(0);
                        jfaVar.S.invalidate();
                    }
                }
                MediaController.x().D0();
                break;
        }
    }
}
