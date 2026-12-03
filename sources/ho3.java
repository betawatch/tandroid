// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
