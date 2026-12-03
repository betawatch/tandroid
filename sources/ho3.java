// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
