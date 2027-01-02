// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ym3 b;

    public /* synthetic */ tm3(ym3 ym3Var, byte b) {
        this.a = b;
        this.b = ym3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ym3 ym3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.d0(ym3Var);
                break;
            default:
                DictationAsr.d0(ym3Var);
                break;
        }
    }
}
