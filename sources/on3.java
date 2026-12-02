// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class on3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sn3 b;

    public /* synthetic */ on3(sn3 sn3Var, byte b) {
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
