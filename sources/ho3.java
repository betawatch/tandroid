// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ho3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lo3 b;

    public /* synthetic */ ho3(lo3 lo3Var, byte b) {
        this.a = b;
        this.b = lo3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lo3 lo3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.M(lo3Var);
                break;
            default:
                DictationAsr.M(lo3Var);
                break;
        }
    }
}
