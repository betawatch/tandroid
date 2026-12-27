// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ts3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ys3 b;

    public /* synthetic */ ts3(ys3 ys3Var, byte b) {
        this.a = b;
        this.b = ys3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ys3 ys3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.e0(ys3Var);
                break;
            default:
                DictationAsr.e0(ys3Var);
                break;
        }
    }
}
