// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ro3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vo3 b;

    public /* synthetic */ ro3(vo3 vo3Var, byte b) {
        this.a = b;
        this.b = vo3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vo3 vo3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.Q(vo3Var);
                break;
            default:
                DictationAsr.Q(vo3Var);
                break;
        }
    }
}
