// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qg2 b;

    public /* synthetic */ lm3(qg2 qg2Var, byte b) {
        this.a = b;
        this.b = qg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qg2 qg2Var = this.b;
        switch (b) {
            case 0:
                ym3[] ym3VarArr = DictationAsr.a;
                ym3 ym3Var = (ym3) qg2Var.b;
                if (DictationAsr.o(ym3Var) != 0) {
                    DictationAsr.s0(ym3Var);
                    break;
                }
                break;
            default:
                DictationAsr.M0((ym3) qg2Var.b, false, new aa6());
                break;
        }
    }
}
