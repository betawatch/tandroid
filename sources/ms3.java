// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ms3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s63 b;

    public /* synthetic */ ms3(s63 s63Var, byte b) {
        this.a = b;
        this.b = s63Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s63 s63Var = this.b;
        switch (b) {
            case 0:
                xs3[] xs3VarArr = DictationAsr.a;
                xs3 xs3Var = (xs3) s63Var.b;
                if (DictationAsr.o(xs3Var) != 0) {
                    DictationAsr.s0(xs3Var);
                    break;
                }
                break;
            default:
                DictationAsr.O0((xs3) s63Var.b, false, new ql6());
                break;
        }
    }
}
