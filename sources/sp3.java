// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xp3 b;

    public /* synthetic */ sp3(xp3 xp3Var, byte b) {
        this.a = b;
        this.b = xp3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xp3 xp3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.e0(xp3Var);
                break;
            default:
                DictationAsr.e0(xp3Var);
                break;
        }
    }
}
