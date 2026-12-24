// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ts3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b73 b;

    public /* synthetic */ ts3(b73 b73Var, byte b) {
        this.a = b;
        this.b = b73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b73 b73Var = this.b;
        switch (b) {
            case 0:
                ft3[] ft3VarArr = DictationAsr.a;
                ft3 ft3Var = (ft3) b73Var.b;
                if (DictationAsr.o(ft3Var) != 0) {
                    DictationAsr.s0(ft3Var);
                    break;
                }
                break;
            default:
                DictationAsr.O0((ft3) b73Var.b, false, new yl6());
                break;
        }
    }
}
