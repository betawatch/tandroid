// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class lr3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yr3 b;

    public /* synthetic */ lr3(yr3 yr3Var, byte b) {
        this.a = b;
        this.b = yr3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yr3 yr3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.U(yr3Var);
                break;
            default:
                DictationAsr.U(yr3Var);
                break;
        }
    }
}
