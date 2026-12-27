// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ss3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xs3 b;

    public /* synthetic */ ss3(xs3 xs3Var, byte b) {
        this.a = b;
        this.b = xs3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xs3 xs3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.e0(xs3Var);
                break;
            default:
                DictationAsr.e0(xs3Var);
                break;
        }
    }
}
