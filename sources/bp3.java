// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ue3 b;

    public /* synthetic */ bp3(ue3 ue3Var, byte b) {
        this.a = b;
        this.b = ue3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ue3 ue3Var = this.b;
        switch (b) {
            case 0:
                np3[] np3VarArr = DictationAsr.a;
                np3 np3Var = (np3) ue3Var.b;
                if (DictationAsr.o(np3Var) != 0) {
                    DictationAsr.s0(np3Var);
                    break;
                }
                break;
            default:
                DictationAsr.O0((np3) ue3Var.b, false, new xf6());
                break;
        }
    }
}
