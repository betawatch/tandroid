// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class do3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ io3 b;

    public /* synthetic */ do3(io3 io3Var, byte b) {
        this.a = b;
        this.b = io3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        io3 io3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.e0(io3Var);
                break;
            default:
                DictationAsr.e0(io3Var);
                break;
        }
    }
}
