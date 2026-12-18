// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class or3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ re3 b;

    public /* synthetic */ or3(re3 re3Var, byte b) {
        this.a = b;
        this.b = re3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        re3 re3Var = this.b;
        switch (b) {
            case 0:
                yr3[] yr3VarArr = DictationAsr.a;
                yr3 yr3Var = (yr3) re3Var.b;
                if (DictationAsr.i(yr3Var) != 0) {
                    DictationAsr.h0(yr3Var);
                    break;
                }
                break;
            default:
                DictationAsr.C0((yr3) re3Var.b, false, new pk6());
                break;
        }
    }
}
