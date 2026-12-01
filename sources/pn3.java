// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sn3 b;

    public /* synthetic */ pn3(sn3 sn3Var, byte b) {
        this.a = b;
        this.b = sn3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sn3 sn3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.J(sn3Var);
                break;
            default:
                DictationAsr.J(sn3Var);
                break;
        }
    }
}
