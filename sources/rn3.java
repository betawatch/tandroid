// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ un3 b;

    public /* synthetic */ rn3(un3 un3Var, byte b) {
        this.a = b;
        this.b = un3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        un3 un3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.J(un3Var);
                break;
            default:
                DictationAsr.J(un3Var);
                break;
        }
    }
}
