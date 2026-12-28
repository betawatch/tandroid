// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bl2 b;

    public /* synthetic */ mp3(bl2 bl2Var, byte b) {
        this.a = b;
        this.b = bl2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bl2 bl2Var = this.b;
        switch (b) {
            case 0:
                xp3[] xp3VarArr = DictationAsr.a;
                xp3 xp3Var = (xp3) bl2Var.b;
                if (DictationAsr.o(xp3Var) != 0) {
                    DictationAsr.s0(xp3Var);
                    break;
                }
                break;
            default:
                DictationAsr.O0((xp3) bl2Var.b, false, new mf6());
                break;
        }
    }
}
