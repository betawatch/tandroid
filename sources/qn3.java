// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tn3 b;

    public /* synthetic */ qn3(tn3 tn3Var, byte b) {
        this.a = b;
        this.b = tn3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tn3 tn3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.J(tn3Var);
                break;
            default:
                DictationAsr.J(tn3Var);
                break;
        }
    }
}
