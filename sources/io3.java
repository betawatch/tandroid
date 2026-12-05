// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class io3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mo3 b;

    public /* synthetic */ io3(mo3 mo3Var, byte b) {
        this.a = b;
        this.b = mo3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mo3 mo3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.Q(mo3Var);
                break;
            default:
                DictationAsr.Q(mo3Var);
                break;
        }
    }
}
