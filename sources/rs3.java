// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class rs3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z63 b;

    public /* synthetic */ rs3(z63 z63Var, byte b) {
        this.a = b;
        this.b = z63Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z63 z63Var = this.b;
        switch (b) {
            case 0:
                dt3[] dt3VarArr = DictationAsr.a;
                dt3 dt3Var = (dt3) z63Var.b;
                if (DictationAsr.o(dt3Var) != 0) {
                    DictationAsr.s0(dt3Var);
                    break;
                }
                break;
            default:
                DictationAsr.O0((dt3) z63Var.b, false, new wl6());
                break;
        }
    }
}
