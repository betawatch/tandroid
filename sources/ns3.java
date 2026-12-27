// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ns3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t63 b;

    public /* synthetic */ ns3(t63 t63Var, byte b) {
        this.a = b;
        this.b = t63Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t63 t63Var = this.b;
        switch (b) {
            case 0:
                ys3[] ys3VarArr = DictationAsr.a;
                ys3 ys3Var = (ys3) t63Var.b;
                if (DictationAsr.o(ys3Var) != 0) {
                    DictationAsr.s0(ys3Var);
                    break;
                }
                break;
            default:
                DictationAsr.O0((ys3) t63Var.b, false, new sl6());
                break;
        }
    }
}
